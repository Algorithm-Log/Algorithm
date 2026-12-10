import java.io.*;
import java.util.*;

public class Main {
	static int N, M;
	static List<int[]> houseList = new ArrayList<>();
	static List<int[]> chickinList = new ArrayList<>();
	static boolean[] selected;
	static int[][] map;
	static int MIN = Integer.MAX_VALUE;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		map = new int[N][N];
		
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < N; j++) {
				int num = Integer.parseInt(st.nextToken());
				// 일반 집인지 치킨 집인지 구분
				if(num == 1) { // 일반 집일 때
					houseList.add(new int[] {i, j});
				}else if(num == 2) { // 치킨집일 때
					chickinList.add(new int[] {i, j});
				}
			}
		}
		
		// 현재 치킨집 개수만큼 초기화
		selected = new boolean[chickinList.size()];
		
		dfs(0);
		
		System.out.println(MIN);
	}
	private static void dfs(int cnt) {
		// M개를 넘으면 x
		if(cnt >= M) return;
		
		for(int i = 0; i < chickinList.size(); i++) {
			if(cnt >= M) continue;
			if(selected[i]) continue;
			selected[i] = true;
			
			// 이 상태에서 true인 치킨집만 집과 거리 계산
			int total = calChickinDis(); // 치킨집의 개수와 좌표만 계속 달라짐
			MIN = Math.min(MIN, total);
			dfs(cnt+1);
			
			selected[i] = false;
		}
	}
	
	// 도시 치킨 거리 계산 메서드
	private static int calChickinDis() {
		int sum = 0;
		for(int i = 0; i < houseList.size(); i++) {
			// 현재 집에서 가장 가까운 치킨집 찾은 후 합계
			sum += findNearChickin(houseList.get(i));
		}
		
		return sum;
	}
	
	// 집에서 제일 가까운 치킨집 찾기
	private static int findNearChickin(int[] rc) {
		// 집의 좌표
		int r = rc[0]; int c = rc[1];
		
		int minDis = Integer.MAX_VALUE;
		for(int i = 0; i < chickinList.size(); i++) {
			// true일 때만 거리 계산 (=골라진 치킨집만 카운팅)
			if(!selected[i]) continue;
			
			int cr = chickinList.get(i)[0];
			int cc = chickinList.get(i)[1];
			// 거리 구하기
			int dis = Math.abs(cr-r) + Math.abs(cc-c); 
			
			// 비교 후 최소값 갱신
			if(minDis > dis) {
				minDis = dis;
			}
		}
		
		return minDis;
	}

}
