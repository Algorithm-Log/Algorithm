import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = Long.MAX_VALUE;
        
        Arrays.sort(times);
        
        long lt = 0;
        long rt = (long) times[times.length - 1] * n;
        
        while(lt <= rt){
            long cnt = 0; 
            long mid = (lt + rt) / 2;
            for(int i = 0; i < times.length; i++){
                cnt += (mid / times[i]);
            }
            if(cnt >= n){ // MID분 동안 n명 처리할 시간이 충분하다는 뜻
                answer = Math.min(answer, mid);
                rt = (mid - 1);
            }
            else if(cnt < n){
                lt = (mid + 1);
            }
        }
        
        return answer;
    }
}