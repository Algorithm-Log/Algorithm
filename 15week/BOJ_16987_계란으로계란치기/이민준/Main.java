import java.io.*;
import java.util.*;

public class Main {
	static int[][] arr;
	static int max, N;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		N = Integer.parseInt(br.readLine());
		StringTokenizer st;
		
		arr = new int[N][2];
		for(int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			arr[i][0] = Integer.parseInt(st.nextToken());
			arr[i][1] = Integer.parseInt(st.nextToken());
		}
		
		max = -1;
		dfs(0, 0);
		
		System.out.print(max);
	}
	
	public static void dfs(int brokenEggCnt, int currentIdx) {
		// 값 갱신
		max = Math.max(max, brokenEggCnt);
		
		// 방향이 오른쪽으로만 가기에 맨 끝보다 넘어섰다면 끝내기
		if(currentIdx >= arr.length) return;
		
		// 현재 들 계란의 위치가 깨져있다면
		if(arr[currentIdx][0] <= 0) {
			dfs(brokenEggCnt, currentIdx+1);
			return;
		}
		
		// 조건 성립되면: 더이상 칠 계란이 없을 때 return
		// 깬 계란이 전체 개수-1일 때 끝
		if(brokenEggCnt == arr.length - 1) return;
		
		for(int i = 0; i < N; i++) {
			// 자기 자신이 아니고
			// 이미 깨진 계란은 취급 x
			if(i == currentIdx) continue;
			if(arr[i][0] <= 0) continue;
			
			// 든 계란을 다음 계란 치기
			brokenEgg(currentIdx, i, 1); // 현재 들고있는 계란과 부술 계란
			
			// 계란 깨졌는지 확인
			int bEgg = 0;
			if(arr[currentIdx][0] <= 0) bEgg++;
			if(arr[i][0] <= 0) bEgg++;
			
			// 들어가기
			dfs(brokenEggCnt + bEgg, currentIdx+1); // 현재 들고있는 계란이 깨졌든 깨지지 않았든 오른쪽 계란으로.
			
			// 되돌리기
			brokenEgg(currentIdx, i, -1);
		}
		
	}

	private static void brokenEgg(int currentIdx, int i, int pm) {
		arr[currentIdx][0] -= arr[i][1] * pm; // 뺄 때, 더할 때를 구분하기 위해 pm을 곱해줌.
		arr[i][0] -= arr[currentIdx][1] * pm;
	}
}
