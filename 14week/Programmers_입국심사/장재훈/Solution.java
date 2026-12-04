import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        
        Arrays.sort(times);
        
        long max = (long) times[0] * n;
        long min = times[0];
        
        while (min < max) {
            long mid = (max + min)/2;
            long count = 0;
            for (int time : times) {
                count += mid/time;
                if (count >= n) break; // 이미 지금 시간에서 사람을 다 할당이 가능하다면 stop
            }
            
            if (count >= n) {
                max = mid;
            }
            else {
                min = mid + 1; // mid는 정답이 아니니까 범위에서 제외
            }
        }
        
        answer = min;
        return answer;
    }
}