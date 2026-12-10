import java.util.*;
import java.io.*;

public class Main {
    static int n, m, answer;
    static int[][] map;
    static List<int[]> homeList;
    static List<int[]> chickenList;
    static boolean[] visited;
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        //0은 빈칸, 1은 집, 2는 치킨 집.
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        map = new int[n][n];
        homeList = new ArrayList<>();
        chickenList = new ArrayList<>();
        
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < n; j++){
                map[i][j] = Integer.parseInt(st.nextToken());
                if(map[i][j] == 1){ //집 일 때
                    homeList.add(new int[]{i,j});
                }
                else if(map[i][j] == 2){ //치킨 집 일 때
                    chickenList.add(new int[]{i,j});
                }
            }
        }
        visited = new boolean[chickenList.size()];

        answer = Integer.MAX_VALUE;
        dfs(0, 0);
        System.out.println(answer);
    }
    public static void dfs(int index, int cnt){
        if(cnt == m){ // 다 골랏음. 거리 계산.
            int sum = 0;
            for (int i = 0; i < homeList.size(); i++) {
                int min = Integer.MAX_VALUE;
                for (int j = 0; j < chickenList.size(); j++) {
                        if(visited[j]){ // 선택 됐다는 뜻
                            int[] home = homeList.get(i);
                            int[] chicken = chickenList.get(j);
                            int dis = Math.abs(home[0] - chicken[0]) + Math.abs(home[1] - chicken[1]);
                            min = Math.min(dis, min);
                        }
                }
                sum += min;
            }
            answer = Math.min(answer, sum);
            return ;
        }
        if(index == chickenList.size()){ //더이상 고를 치킨집이 없다
            return ;
        }
        
        //포함 시킬 경우
        visited[index] = true;
        dfs(index + 1, cnt + 1);
        visited[index] = false;
        //포함 시키지 않을 경우
        dfs(index + 1, cnt);
    }
}