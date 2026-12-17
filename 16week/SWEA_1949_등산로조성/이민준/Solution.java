import java.io.*;
import java.util.*;

public class Solution {
	static int N, K, map[][];
	static int[] dr = {0, 0, -1, 1};
	static int[] dc = {-1, 1, 0, 0};
	static boolean[][] visited;
	static int resultMax;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		for(int tc = 1; tc <= T; tc++) {
			st = new StringTokenizer(br.readLine());
			N = Integer.parseInt(st.nextToken());
			K = Integer.parseInt(st.nextToken());
			map = new int[N][N];
			
			int max = 0; // 지도 안에서 최대값을 구하기 위한 변수
			for(int i = 0; i < N; i++) {
				st = new StringTokenizer(br.readLine());
				for(int j = 0; j < N; j++) {
					map[i][j] = Integer.parseInt(st.nextToken());
					
					max = Math.max(max, map[i][j]);
				}
			}
			
			resultMax = -1;
			for(int i = 0; i < N; i++) {
				for(int j = 0; j < N; j++) {
					visited = new boolean[N][N];
					if(map[i][j] == max) {
						dfs(i, j, 1, false);
					}
				}
			}
			sb.append('#').append(tc).append(' ').append(resultMax).append('\n');
		}
		System.out.print(sb.toString());
	}
	
	private static void dfs(int r, int c, int cnt, boolean ch) {
		resultMax = Math.max(resultMax, cnt);
		// 들어왔을 때 방문처리
		visited[r][c] = true;
		for(int d = 0; d < 4; d++) {
			int nr = r + dr[d];
			int nc = c + dc[d];
			
			// 지도 안에 있는지 확인 및 현재 길에서 방문한 적 있는지 확인
			if(nr < 0 || nr >= N || nc < 0 || nc >= N || visited[nr][nc]) continue;
			
			// 작다면 바로 진입
			if(map[r][c] > map[nr][nc]) {
				dfs(nr, nc, cnt+1, ch);
			}
			// 크거나 같을 때
			else {
				// 등산로를 깎은 적 있는지 확인
				if(ch) continue;
				
				int sValue = (map[nr][nc]-map[r][c]+1);
				// 최소로 깎을 수 있는 차이가 K를 넘지 못한다면 나감
				if(K < sValue) continue;
				
				map[nr][nc] -= sValue;
				dfs(nr, nc, cnt+1, !ch);
				map[nr][nc] += sValue;
			}
		}
		visited[r][c] = false;
	}
}
