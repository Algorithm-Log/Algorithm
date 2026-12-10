import java.io.*;
import java.util.*;

public class Main {
    static int N, result;
    static int[][] eggs;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        eggs = new int[N][2];
        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            eggs[i][0] = Integer.parseInt(st.nextToken());
            eggs[i][1] = Integer.parseInt(st.nextToken());
        }

        solvePuzzle(0, 0);

        StringBuilder sb = new StringBuilder();
        sb.append(result);

        System.out.print(sb.toString());
    }

    static void solvePuzzle(int idx, int brokenEggs) {
        // 지금 깰 수 있는 계란의 수가 깨진 계란의 수보다 적으면 stop
        // if (N - idx + brokenEggs <= result) return;
        if (idx >= N) {
            if (result < brokenEggs) result = brokenEggs;
            return;
        }
        // 지금 든 계란이 깨져있는가
        if (eggs[idx][0] <= 0) {
            solvePuzzle(idx+1, brokenEggs);
            return;
        }
        int hitCnt = 0;
        // 0으로 돌릴 수 있는 애들 다 돌린다.
        for (int i = 0; i < N; i++) {
            // 타겟이 되는 계란이 깨져있는가
            if (eggs[i][0] <= 0 || idx == i) continue;
            hitCnt += 1;
            eggs[idx][0] -= eggs[i][1];
            eggs[i][0] -= eggs[idx][1];
            if (eggs[idx][0] <= 0) brokenEggs += 1;
            if (eggs[i][0] <= 0) brokenEggs += 1;
            // System.out.println("[idx]: " + idx + " [i]: " + i);
            solvePuzzle(idx+1, brokenEggs);
            if (eggs[idx][0] <= 0) brokenEggs -= 1;
            if (eggs[i][0] <= 0) brokenEggs -= 1;
            // hitCnt -= 1;
            eggs[idx][0] += eggs[i][1];
            eggs[i][0] += eggs[idx][1];
        }

        if (hitCnt == 0) {
            solvePuzzle(idx+1, brokenEggs);
        }
    }
}

// 내가 혼자서 푼 코드

// 계란 깨기
// 조건 1 : 현재 든 계란이 깨져있지 않아야 한다.
// 조건 2 : 깨려는 계란이 깨져있지 않아야 한다.
// 조건 3 : 마지막 계란으로도 남은 계란을 쳐야한다.
// 조합으로 풀어야 한다.

// 재귀
    // for문으로 재귀 태운다.
// 무조건 왼쪽거를 들게 해야한다. -> 무조건 N번 턴이 돈다. -> 근데 이 N번 턴이 몇번이나 돌까 (최대 조합 횟수 만큼 도는데,,,)
// 든 계란이 뭘 치게할지만 조합 해야한다.

// 드는 계란을 한 사이클이 돌때마다 0번부터 다시 올라가게 해야하는데 그러면 for문을 써야하고, 0번부터 돌려야하는데, 재귀를 태우면 for는 다시 0번부터 도니까 곤란한데,,,
// 아니다. visited를 관리할 필요가 없네. 무조건 0번부터 도니까.
// 그냥 for문 두개 써서 조합 만들면 되는데,,,