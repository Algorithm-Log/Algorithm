import java.io.*;
import java.util.*;

public class Main {
    static int N, M, answer;            // N: 도시 크기, M: 남길 치킨집 수, answer: 도시 치킨 거리의 최솟값
    static List<int[]> house, chicken;  // 집 좌표 {r, c} 목록, 치킨집 좌표 {r, c} 목록
    static int[] candidate;             // 현재 조합에서 선택된 치킨집의 인덱스 (chicken 리스트 기준)

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        house = new ArrayList<>();
        chicken = new ArrayList<>();
        candidate = new int[M];
        answer = Integer.MAX_VALUE;     // 최솟값 비교를 위해 가장 큰 값으로 초기화

        // 지도를 읽으면서 집(1)과 치킨집(2)의 좌표만 저장한다.
        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine(), " ");

            for (int c = 0; c < N; c++) {
                int cur = Integer.parseInt(st.nextToken());
                if (cur == 1) house.add(new int[]{r, c});
                else if (cur == 2) chicken.add(new int[]{r, c});
            }
        }

        // 0번 치킨집부터, 지금까지 0개 선택한 상태에서 조합 탐색을 시작한다.
        combine(0, 0);

        System.out.print(answer);
    }

    // 치킨집 인덱스 조합 생성 (백트래킹)
    // start: 이번에 고를 수 있는 가장 앞 인덱스 / cnt: 지금까지 고른 치킨집 수
    static void combine(int start, int cnt) {
        // M개를 모두 골랐으면 이 조합의 도시 치킨 거리를 계산하고 되돌아간다.
        if (cnt == M) {
            calcChickenDistance();
            return;
        }

        // start부터 탐색해야 이미 지나간 인덱스를 다시 고르지 않아 중복 조합이 생기지 않는다.
        for (int i = start; i < chicken.size(); i++) {
            candidate[cnt] = i;         // cnt번째 자리에 i번 치킨집 선택 (다음 호출에서 덮어써지므로 선택 해제가 필요 없다)
            combine(i + 1, cnt + 1);    // 다음 선택은 i 이후 인덱스에서만 한다.
        }
    }

    // 현재 candidate 조합 기준으로 도시의 치킨 거리를 구하고 answer를 갱신한다.
    static void calcChickenDistance() {
        int sum = 0;                    // 이 조합에서의 도시 치킨 거리 (모든 집의 치킨 거리 합)

        for (int i = 0; i < house.size(); i++) {
            int minDistance = Integer.MAX_VALUE;    // i번 집의 치킨 거리

            // 선택된 치킨집들 중 i번 집과 가장 가까운 거리를 찾는다.
            for (int idx : candidate) {
                int distance = calcDistance(
                    house.get(i)[0],
                    house.get(i)[1],
                    chicken.get(idx)[0],
                    chicken.get(idx)[1]
                );
                if (distance < minDistance) {
                    minDistance = distance;
                }
            }
            sum += minDistance;
        }

        // 이전까지의 최솟값보다 작으면 갱신한다.
        if (answer > sum) answer = sum;
    }

    // 맨해튼 거리: |r1 - r2| + |c1 - c2|
    static int calcDistance(int r1, int c1, int r2, int c2) {
        return Math.abs(r1 - r2) + Math.abs(c1 - c2);
    }
}
