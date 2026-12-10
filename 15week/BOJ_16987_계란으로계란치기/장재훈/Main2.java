import java.io.*;
import java.util.*;

public class Main2 {
    static int N, answer;
    static int[] S, W; // S: 내구도, W: 무게
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        S = new int[N];
        W = new int[N];

        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            S[i] = Integer.parseInt(st.nextToken());
            W[i] = Integer.parseInt(st.nextToken());
        }

        dfs(0, 0);

        StringBuilder sb = new StringBuilder();
        sb.append(answer);

        System.out.print(sb.toString());
    }

    static void dfs(int idx, int broken) {
        // 종료 조건 (마지막 계란까지 다 돌았으면 갱신 후 종료)
        if (idx == N) {
            answer = Math.max(answer, broken);
            return;
        }

        // 1. 들고 있는 계란이 깨져있다면 다음 계란으로
        if (S[idx] <= 0) {
            dfs(idx+1, broken);
            return; // 이거 왜 리턴? -> 이 아래의 로직은 돌 필요가 없기 때문!
        }

        // 계란을 한번이라도 쳤는가를 저장 (계란 한번도 안쳤으면 그대로 재귀 종료시키기 위함)
        boolean hit = false;
        
        // 2. 지금 들고 있는 계란으로 다른 계란들 다 쳐보기 시도
        for (int i = 0; i < N; i++) {
            // 칠 수 없는 계란이라면 스킵 (자기 자신 or 이미 깨진 계란)
            if (i == idx || S[i] <= 0) continue;

            // 서로의 무게만큼 내구도를 깎는다
            hit = true;
            S[i] -= W[idx];
            S[idx] -= W[i];

            // 이번 충돌로 새로 깨진 계란 수를 센다 (0, 1, 2개 중 하나)
            int newBrokenEgg = 0;
            if (S[i] <= 0) newBrokenEgg += 1;
            if (S[idx] <= 0) newBrokenEgg += 1;
            
            // 다음 계란으로 재귀 호출한다
            dfs(idx+1, broken + newBrokenEgg);

            // 되돌리기: 깎은 내구도를 복구한다
            S[i] += W[idx];
            S[idx] += W[i];
        }

        // 칠 타겟이 하나도 없었으면 그냥 다음 계란으로 넘어간다
        if (!hit) dfs(idx+1, broken);
    }
}

/*
// 전역: N, S[], W[], answer = 0

dfs(idx, broken):

    // [1] 종료 조건: 마지막 계란까지 다 들었으면 결과를 갱신하고 끝낸다
    if (____):
        answer = max(answer, ____)
        return

    // [2] 들고 있는 계란이 이미 깨졌으면 치지 않고 다음 계란으로 넘어간다
    if (S[idx] <= 0):
        dfs(____, broken)
        return

    // [3] 한 번이라도 쳤는지 기록하는 변수 (칠 타겟이 없는 경우를 구분하기 위함)
    hit = false

    // [4] 모든 타겟 후보를 시도한다
    for i in 0 .. N-1:

        // [4-1] 타겟이 될 수 없는 경우는 건너뛴다 (자기 자신, 이미 깨진 계란)
        if (____ or ____):
            continue

        hit = true

        // [4-2] 선택: 서로의 무게만큼 내구도를 깎는다
        S[idx] -= ____
        S[i]   -= ____

        // [4-3] 이번 충돌로 새로 깨진 계란 수를 센다 (0, 1, 2개 중 하나)
        newBroken = 0
        if (S[idx] <= 0): newBroken += 1
        if (S[i]   <= 0): newBroken += 1

        // [4-4] 다음 계란으로 재귀 호출한다
        dfs(____, broken + newBroken)

        // [4-5] 되돌리기: 깎은 내구도를 복구한다 (broken은 인자로 넘겼으므로 복구 불필요)
        S[idx] += ____
        S[i]   += ____

    // [5] 칠 타겟이 하나도 없었으면 그냥 다음 계란으로 넘어간다
    if (hit == false):
        dfs(____, broken)
*/