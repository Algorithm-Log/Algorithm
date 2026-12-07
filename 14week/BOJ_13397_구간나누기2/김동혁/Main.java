import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] arr = new int[n];

        st = new StringTokenizer(br.readLine());

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        // 배열 입력 및 전체 최솟값, 최댓값 구하기
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());

            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]);
        }

        // 탐색 범위: 0 ~ 전체 배열의 최대 점수
        int left = 0;
        int right = max - min;

        while (left < right) {

            // mid: 허용하는 최대 구간 점수
            int mid = left + (right - left) / 2;

            // 첫 번째 구간 초기화
            int cnt = 1;
            int curMin = arr[0];
            int curMax = arr[0];

            // 그리디: 허용 점수 내에서 구간을 최대한 길게 구성
            for (int i = 1; i < n; i++) {

                curMin = Math.min(curMin, arr[i]);
                curMax = Math.max(curMax, arr[i]);

                int diff = curMax - curMin;

                // 허용 점수 초과 시 현재 원소부터 새로운 구간 시작
                if (diff > mid) {
                    cnt++;
                    curMin = arr[i];
                    curMax = arr[i];

                    // 구간 개수가 M을 초과하면 조기 종료
                    if (cnt > m) {
                        break;
                    }
                }
            }

            if (cnt > m) {
                // 구간 개수가 너무 많으므로 허용 점수 증가
                left = mid + 1;
            } else {
                // M개 이하로 나눌 수 있으므로 더 작은 점수 탐색
                right = mid;
            }
        }

        // 최초로 조건을 만족하는 최소 점수
        System.out.println(left);
    }
}
