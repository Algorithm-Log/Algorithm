import java.util.*;
import java.io.*;

/*
 * 설계 전략
 * 1. 계란이 최대 8개이므로 DFS와 백트래킹으로 가능한 타격 대상을 모두 탐색한다.
 * 2. 손에 드는 순서는 왼쪽부터 고정하고, 현재 계란으로 칠 대상만 선택한다.
 * 3. 내구도와 파손 여부를 변경한 뒤 다음 계란으로 진행하고, 재귀 종료 후 복구한다.
 * 4. 이번 충돌에서 새로 깨진 개수만 addCnt에 담아 cnt + addCnt를 전달한다.
 * 5. 모든 계란을 확인하면 깨진 계란 수의 최댓값을 갱신한다.
 */
public class Main {

    static int answer;
    static int n;
    static int[][] eggs; // [i][0]: 내구도, [i][1]: 무게
    static boolean[] broken; // 각 계란의 파손 여부

    static void dfs(int tempEgg, int cnt) {
        // 마지막 계란까지 확인했으면 최댓값 갱신
        if (tempEgg == n) {
            answer = Math.max(answer, cnt);
            return;
        }

        // 손에 든 계란이 깨졌으면 다음 계란으로 이동
        if (broken[tempEgg]) {
            dfs(tempEgg + 1, cnt);
            return;
        }

        // 손에 든 계란을 제외하고 타격 가능한 계란이 있는지 확인
        boolean allBroken = true;
        for (int i = 0; i < n; i++) {
            if (i == tempEgg) continue;
            if (!broken[i]) {
                allBroken = false;
                break;
            }
        }

        // 타격할 다른 계란이 없으면 다음 계란으로 이동
        if (allBroken) {
            dfs(tempEgg + 1, cnt);
            return;
        }

        // 깨지지 않은 다른 계란을 하나씩 타격 대상으로 선택
        for (int i = 0; i < n; i++) {
            if (tempEgg == i) continue;
            if (broken[i]) continue;

            // 다른 선택을 탐색할 때 복구할 수 있도록 충돌 전 상태 저장
            int originTempEgg = eggs[tempEgg][0];
            int originEgg = eggs[i][0];
            boolean originTempEggState = broken[tempEgg];
            boolean originEggState = broken[i];

            int addCnt = 0; // 이번 충돌에서 새롭게 깨진 계란 수

            // 손에 든 계란의 내구도를 대상 계란의 무게만큼 감소
            eggs[tempEgg][0] -= eggs[i][1];
            if (eggs[tempEgg][0] <= 0) {
                broken[tempEgg] = true;
                addCnt++;
            }

            // 대상 계란의 내구도를 손에 든 계란의 무게만큼 감소
            eggs[i][0] -= eggs[tempEgg][1];
            if (eggs[i][0] <= 0) {
                broken[i] = true;
                addCnt++;
            }

            // 현재 cnt는 변경하지 않고 다음 재귀에 누적 개수 전달
            dfs(tempEgg + 1, cnt + addCnt);

            // 다음 타격 대상을 탐색하기 전에 내구도와 파손 상태 복구
            eggs[tempEgg][0] = originTempEgg;
            eggs[i][0] = originEgg;
            broken[tempEgg] = originTempEggState;
            broken[i] = originEggState;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        answer = 0;
        n = Integer.parseInt(br.readLine());
        eggs = new int[n][2];
        broken = new boolean[n];

        // 계란의 내구도와 무게 입력
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            eggs[i][0] = Integer.parseInt(st.nextToken());
            eggs[i][1] = Integer.parseInt(st.nextToken());
        }

        dfs(0, 0);
        System.out.println(answer);
    }
}
