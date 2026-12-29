import java.io.*;
import java.util.*;

public class Solution {
    static int[][] map;
    static boolean[][] visited;
    static int N, K, answer;
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};
    
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		
		int T = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= T; tc++) {
		    st = new StringTokenizer(br.readLine());
		    N = Integer.parseInt(st.nextToken());
		    K = Integer.parseInt(st.nextToken());
		    answer = 0;
		    map = new int[N][N];
		    visited = new boolean[N][N];
		    
		    // 꼭대기 값
		    int top = 0;
		    
		    for (int i = 0; i < N; i++) {
		        st = new StringTokenizer(br.readLine());
		        for (int j = 0; j < N; j++) {
		            int cur = Integer.parseInt(st.nextToken());
		            map[i][j] = cur;
		            if (cur > top) top = cur;
		        }
		    }
		    
		    for (int r = 0; r < N; r++) {
		        for (int c = 0; c < N; c++) {
		            // 꼭대기 값이 같다면 시작
		            if (map[r][c] == top) {
		                visited[r][c] = true;
		                findTrail(1, visited, r, c, false);
		                visited[r][c] = false;
		            }
		        }
		    }
		    
		    
		    sb.append("#").append(tc).append(" ").append(answer).append("\n");
		}
		
		System.out.print(sb.toString());
	}
	
	// depth: 등산로 길이, visited: 방문 여부, r: 현재 위치 행, c: 현재 위치 열, isCut: 지형 깎았는지 여부 
	static void findTrail(int depth, boolean[][] visited, int r, int c, boolean isCut) {
	    // 1. 최대거리 업데이트
	    // 지금의 깊이랑 기존의 최대 깊이 크기 비교 (Math.max())
	    if (answer < depth) {
	        answer = depth;
	       // System.out.println("[r]: " + r + " [c]: " + c + " [depth]: " + depth);
	    }
	   // answer = Math.max(answer, depth);
	    // 2. 지금 위치 방문처리하고 4방 탐색
	    // 현재 위치 값 저장
	    int curHeight = map[r][c];
	    // 이번 턴에 지형 깎았는지 여부
	    boolean curCut = false;
	    for (int i = 0; i < 4; i++) {
	        int nr = r + dr[i];
	        int nc = c + dc[i];
	        // - 배열 범위를 벗어나는지 확인 (isInRange)
	        if (!isInRange(nr, nc)) continue;
            // - 이미 방문한 곳인지 확인
            if (visited[nr][nc]) continue;
            // - 지금 위치값이 다음 가려는 곳의 값보다 큰지 확인
            int nextHeight = map[nr][nc];
            if (curHeight <= nextHeight) {
                // - 지금 위치값이 더 작다면, 다음 가려는 곳의 값을 줄일 수 있는지 ((지금 위치 값 - 다음 가려는 곳 값 + 1) 보다 k가 크거나 같은지 확인   )
                if (!isCut && (nextHeight - curHeight + 1) <= K) {
                    // - 가능하다면, k만큼 다음 위치 값을 줄이고, 값을 줄인걸 boolean true로 flag
                    map[nr][nc] = curHeight - 1;
                    curCut = true;
                    isCut = true;
                }
                // - 다음으로 못간다면 continue;
                else continue;
            }
            
            // - 다음으로 갈 수 있다면, 방문 처리, 깊이 1 증가시키고, 재귀
            visited[nr][nc] = true;
            // System.out.println("(" + r + ", " + c + ")" + " -> " + "(" + nr + ", " + nc + ")" + " [isCut]: " + isCut + " [curCut]: " + isCut);
            findTrail(depth + 1, visited, nr, nc, isCut);
            
            // - 재귀 끝나면 해당 위치 방문 처리 해제 및 값을 바꿨다면, 그 바꾼 값 원복. (+ isCut의 상태도 false로 바꿔줘야한다!)
            visited[nr][nc] = false;
            if (curCut) {
                map[nr][nc] = nextHeight;
                isCut = false;
            }
	    }
	}
	
	// 배열 벗어나는지 여부 계산
	static boolean isInRange(int r, int c) {
	    return (r >= 0 && r < N && c >= 0 && c < N);
	}
}

/*
[문제 읽기]
    입력: N=맵 크기, K=한칸을 줄일 수 있는 깊이
    출력: 가장 긴 탐색 가능 길이
    규칙: 맵의 한 곳의 수를 줄일 수 있음 | 가장 큰 숫자부터 시작 -> 높은 곳에서 낮은 쪽으로 이동
    동작: 순차적! (4방 이동 가능)
    종료: 지금 맵에서 제일 높은 곳들을 4방으로 모두 탐색 다 마쳤을 때 종료
*/

/*
[문제 재정의]
    변경되는 시작점에서 상하좌우로 높이가 낮아질 때까지 무한 탐색 (단, 한번은 높이 조절 할 수 있다.
*/

/*
[제약조건 분석]
    최대 입력: N: 8, K: 5
    자료구조: 배열 탐색
    상태(순서로 어떤 상태를 갱신?): 그런건 없음. (하나 있다면, 땅을 깎았는지 여부에 따라 땅 파기 가능)
    분기 조건: 다음칸 탐색이 가능한가 불가능한가
    종료 조건: 모든 출발지 탐색을 다 마쳤을 때
    "완탐 가능" -> 백트래킹 구현
*/

/*
[수도 코드]

- 자료구조
map: 맵 정보 저장
visited: 방문 여부 저장
dr, dc: 상하좌우 저장

- 백트래킹
1. 최대거리 업데이트
    지금의 깊이랑 기존의 최대 깊이 크기 비교 (Math.max())
2. 지금 위치 방문처리하고 4방 탐색
    - 배열 범위를 벗어나는지 확인 (isInRange)
    - 이미 방문한 곳인지 확인
    - 지금 위치값이 다음 가려는 곳의 값보다 큰지 확인
    - 지금 위치값이 더 작다면, 다음 가려는 곳의 값을 줄일 수 있는지
        - 줄일 수 있다면, (지금 위치 값 - 다음 가려는 곳 값 + 1) 보다 k가 크거나 같은지 확인
            - 가능하다면, k만큼 다음 위치 값을 줄이고, 값을 줄인걸 boolean true로 flag
    - 다음으로 못간다면 continue;
    - 다음으로 갈 수 있다면, 방문 처리, 깊이 1 증가시키고, 재귀
    - 재귀 끝나면 해당 위치 방문 처리 해제 및 값을 바꿨다면, 그 바꾼 값 원복.
*/

/*
[설계 검증]
손풀이로 해봤을 때, 가능.
*/

// 방문 처리 위치를 잘못 잡은 듯