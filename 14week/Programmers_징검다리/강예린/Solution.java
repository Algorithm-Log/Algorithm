import java.util.*;
class Solution {
    public int solution(int distance, int[] rocks, int n) {

        int left= 0;
        int right= distance;
        int m= rocks.length;

        Arrays.sort(rocks);

        int[] diff= new int[m+1];
        diff[0]= rocks[0];
        diff[m]= distance- rocks[m-1];

        for(int i= 1; i< m; i++){
            diff[i]= rocks[i]- rocks[i-1];
        }


        while(left <= right){
            int mid= (left+ right)/2;

            // 돌 몇개 뽑는지
            int cnt= 0;

            // 지금까지의 거리 합
            int total= diff[0];

            // 최솟값을 mid로 만들려면 몇개의 돌을 뽑아야하나
            for(int i= 1; i< diff.length; i++){

                // 최소값이 mid보다 작으면 안됨 돌뽑아서 키워야함
                if(total < mid) {
                    total+= diff[i];
                    cnt++;

                } else total= diff[i];
            }

            if(total < mid) cnt++;

            if(cnt> n) right= mid-1;
            else left= mid+1;

        }

        return right;
    }
}