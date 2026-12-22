import java.util.*;
import java.io.*;

class Solution
{
    static int n, k , answer, len;
    static int[][] map;
    static boolean[][] visited;
    static int[] dx = {0,1,0,-1};
    static int[] dy = {1,0,-1,0};
    static boolean cutUsed;
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine());

		for(int test_case = 1; test_case <= T; test_case++)
		{
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());
            k = Integer.parseInt(st.nextToken());
            map = new int[n][n];
            for(int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());
                for(int j = 0; j < n; j++){
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            answer = 0;
            len = 1;
            cutUsed = false;
            visited = new boolean[n][n];

            int max = 0;

            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    max = Math.max(max, map[i][j]);
                }
            }

            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                if(max == map[i][j]){
                    visited[i][j] = true;
                    dfs(i,j);
                    visited[i][j] = false;
                    }
                }
            }
            System.out.println("#" + test_case + " " + answer);
		}
	}
    public static void dfs(int r, int c){
        if(len > answer){
            answer = len;
        }
        for(int i = 0; i < 4; i++){
            int row = r + dx[i];
            int col = c + dy[i];
            if(row >= 0 && row < n && col >= 0 && col < n && !visited[row][col]){
                if(map[r][c] > map[row][col]){
                    len++;
                    visited[row][col] = true;
                    dfs(row, col);
                    visited[row][col] = false;
                    len--;
                }
                else if(!cutUsed && map[r][c] > (map[row][col] - k)){
                    cutUsed = true;
                    int tmp = map[row][col];
                    map[row][col] = map[r][c] -1;
                    len++;
                    visited[row][col] = true;
                    dfs(row, col);
                    len--;
                    visited[row][col] = false;
                    map[row][col] = tmp;
                    cutUsed = false;
                }
            }
        }
    }
}