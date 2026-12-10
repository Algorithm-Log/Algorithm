class Solution {

    private static boolean[] visited;
    private static int answer;

    private static void play(int now, int[][] dungeons, int cnt){

        answer= Math.max(answer, cnt);

        for(int i=0; i< dungeons.length; i++){

            if(!visited[i]){
                visited[i]= true;

                int[] dungeon= dungeons[i];

                if(dungeon[0]<= now) play(now-dungeon[1], dungeons, cnt+1);

                visited[i]= false;
            }

        }
    }
    public int solution(int k, int[][] dungeons) {
        visited= new boolean[dungeons.length];
        answer=0;
        play(k, dungeons, 0);
        return answer;
    }
}