class Solution {
    static int answer;
    static boolean[] visited;
    public int solution(int k, int[][] dungeons) {
        answer = 0;
        visited = new boolean[dungeons.length];
        
        dfs(0,k,dungeons,0);
        
        return answer;
    }
    public void dfs(int index, int k, int[][] dungeons, int cnt){
        if(index == dungeons.length){
            answer = Math.max(answer, cnt);
            return;
        }
        
        for(int i = 0; i < dungeons.length; i++){
            if(dungeons[i][0] <= k && !visited[i]){
                visited[i] = true;
                dfs(index + 1, k - dungeons[i][1], dungeons, cnt + 1);
                visited[i] = false;
            }
            else{
                dfs(index + 1, k, dungeons, cnt);
            }
        }
    }
}