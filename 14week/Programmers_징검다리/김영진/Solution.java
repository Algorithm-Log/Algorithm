import java.util.*;

class Solution {
    public int solution(int distance, int[] rocks, int n) {
        int answer = 0;
        
        Arrays.sort(rocks);
        int lt = 0;
        int rt = distance;
                
        while(lt <= rt){
            int prev = 0;//앞자리에 있는 돌
            int cnt = 0;//현재 제거한 돌의 개수
            int mid = (lt + rt) / 2; //원하는 최소 거리 (answer)
            for(int i = 0; i < rocks.length; i++){
                if(rocks[i] - prev < mid ){ //바위를 제거해야함
                    cnt++;
                }
                else if(rocks[i] - prev >= mid){ //유지
                    prev = rocks[i];
                }
        }
            if(distance - prev < mid){ // 도착 지점과 prev 돌과의 거리를 확인하는 것
                cnt++;
            }
            if(cnt <= n){ // 최소 거리 확보, 돌을 더 제거해도 되는거임
                lt = mid + 1;
                answer = Math.max(answer, mid);
            }
            else {
                rt = mid - 1;
            }
        }
        
        return answer;
    }
}