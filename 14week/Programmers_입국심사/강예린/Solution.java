import java.util.*;

class Solution {
    public long solution(int n, int[] times) {

        Arrays.sort(times);

        long start= 0;
        long end= (long) n*times[times.length -1];

        while(start <= end){

            long mid= (start + end)/ 2;
            long total= 0;

            for(long time : times){
                total += mid/time;
            }

            if (total >= n) {
                end= mid-1;
            } else {
                start= mid +1;
            }

        }

        return start;
    }
}