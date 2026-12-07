import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        // 배열 길이
        int N = Integer.parseInt(st.nextToken());
        // 최대 구간 수
        int M = Integer.parseInt(st.nextToken());
        
        // 배열 값 갱성
        st = new StringTokenizer(br.readLine(), " ");
        // 배열 입력
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] arrMinMax = calcMinMax(arr);
        /* 정답 탐색 범위 */
        // 하한
        // 배열 길이가 구간 개수랑 같다면 모든 원소가 구간을 차지하므로, 모든 구간의 "최댓값-최솟값=0"이 성립해서 최종 값도 0이 된다.
        int min = 0;
        // 상한 (전체 최대 - 전체 최소)
        int max = arrMinMax[1] - arrMinMax[0];
        
        while (min < max) {
            // 이분 탐색 (구간의 점수의 최댓값의 최소값이라고 가정하는 값)
            // -> 모든 구간에서 점수 허용 상한값
            int mid = min + (max - min)/2;
            
            int curMin = arr[0];
            int curMax = arr[0];
            int cnt = 1; // 구간의 점수 mid 이하인 구간의 개수 카운트
            
            for (int i = 1; i < arr.length; i++) {
                if (curMin > arr[i]) curMin = arr[i];
                if (curMax < arr[i]) curMax = arr[i];

                // mid 값을 넘는다면 새 구간 시작
                if (curMax - curMin > mid) {
                    curMin = arr[i];
                    curMax = arr[i];
                    cnt++;
                }

            }

            // 문제에서 cnt == M도 성공 처리한다 했으니, 등호 필수!
            if (cnt <= M) {
                max = mid;
            }
            else {
                min = mid + 1;
            }
        }

        System.out.println(min);
    }

    static int[] calcMinMax(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int num : arr) {
            if (min > num) {
                min = num;
            }
            if (max < num) {
                max = num;
            }
        }

        return new int[]{min, max};
    }
}

// N개 원소의 배열
// 구간 점수(구간에 속한 최댓값 - 최솟값)의 최댓값이 최소
/* 구간
1. 구간 하나는 하나 이상의 연속된 수
2. 배열의 각 숫자는 하나의 구간에 포함?
*/

// - 내가 처음에 생각한 방식
// 최댓값과 최솟값 M이 무조건 많아야 한다.
// 배열에서 최댓값, 최솟값을 찾는 함수를 먼저 만든다.
// 배열을 받았을 때, 배열을 리턴한다. [min, max]

// [풀이: 이분 탐색(매개 변수 탐색) + 탐욕법]
// 1. 정답의 탐색 범위를 0 ~ (전체 최댓값 - 전체 최솟값)으로 설정
// 2. 범위의 중간값 mid를 구간 점수의 허용 상한으로 가정
// 3. 왼쪽부터 구간을 늘리다가 (최댓값 - 최솟값) > mid이면 새 구간 시작
// 4. 필요한 구간 수가 M 이하이면 가능: 상한을 mid로 줄임 (hi = mid)
// 5. M보다 크면 불가능: 하한을 mid + 1로 올림 (lo = mid + 1)
// 6. lo == hi가 되면 그 값이 구간 점수 최댓값의 최솟값