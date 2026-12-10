class Solution {
    static int length, answer;
    static int[][] dungeons;

    public int solution(int k, int[][] dungeons) {
        this.dungeons = dungeons;
        length = dungeons.length;
        answer = 0;

        dfs(new boolean[length], 0, k);
        return answer;
    }

    static void dfs(boolean[] visited, int cnt, int k) {
        // 1. 현재 상태에서 정답 갱신
        answer = Math.max(answer, cnt);

        // 2. 후보 순회
        for (int i = 0; i < length; i++) {
            // 3. 가지치기: 이미 방문했거나 입장 불가능하면 skip
            if (visited[i] || dungeons[i][0] > k) continue;

            // 4. 선택 - 재귀 - 선택 해제
            visited[i] = true;
            dfs(visited, cnt + 1, k - dungeons[i][1]);
            visited[i] = false;
        }
    }
}