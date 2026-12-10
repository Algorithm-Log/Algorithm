import java.util.*;
import java.io.*;

/*
 * 설계 전략
 * 1. 계란이 최대 8개이므로 DFS와 백트래킹으로 가능한 타격 대상을 모두 탐색한다.
 * 2. 손에 드는 순서는 왼쪽부터 고정하고, 현재 계란으로 칠 대상만 선택한다.
 * 3. 내구도와 파손 여부를 변경한 뒤 다음 계란으로 진행하고, 재귀 종료 후 복구한다.
 * 4. 이번 충돌에서 새로 깨진 개수만 addCnt에 담아 cnt + addCnt를 전달한다.
 * 5. 모든 계란을 확인하면 깨진 계란 수의 최댓값을 갱신한다.
 */
public class Main {

    static int answer;
    static int n;
    static int[][] eggs;
    static boolean[] broken;

    static void dfs(int tempEgg,int cnt){

        // 마지막 까지 다하고 났을때
        if(tempEgg == n){
            answer = Math.max(answer,cnt);
            return;
        }

        // 손에 든 계란 깨졌으면 넘어가기
        if(broken[tempEgg]){
            dfs(tempEgg+1,cnt);
            return;
        }

        // 다른 계란 다깨졌는지 확인
        boolean allBroken = true;
        for(int i =0;i<n;i++){
            if(i==tempEgg) continue; // ** 손에든 계란 제외 안하면 다른거 다깨져도, 이거떔에 다른계란 다 안깨진거처럼됨.
            if(!broken[i]){
                allBroken = false;
                break;
            }
        }

        // 다깨졌으면 다음으로 넘어가기
        if(allBroken){
            dfs(tempEgg+1,cnt);
            return;
        }

        // 다 안깨졌으면 남은거 중에서 고르기
        for(int i=0; i<n; i++){
            if(tempEgg == i) continue; // 손에든거는 패스
            if(broken[i]) continue; // 깨진것도 패스

            int originTempEgg = eggs[tempEgg][0]; // 손에든 계란 원래 내구도
            int originEgg = eggs[i][0]; // 고른 계란 원래 내구도
            boolean originTempEggState = broken[tempEgg]; // 손에든 계란 원래 상태
            boolean originEggState = broken[i]; // 고른 계란 원래 상태

            int addCnt = 0;

            eggs[tempEgg][0] -= eggs[i][1]; // 손에든 계란 내구도 감소
            if(eggs[tempEgg][0] <=0 ){
                broken[tempEgg] = true;
                addCnt++;
            }

            eggs[i][0] -= eggs[tempEgg][1]; // 고른 계란 내구도 감소
            if(eggs[i][0] <= 0){
                broken[i] = true;
                addCnt++;
            }

            dfs(tempEgg+1,cnt+addCnt);

            eggs[tempEgg][0] = originTempEgg;
            eggs[i][0] = originEgg;
            broken[tempEgg] = originTempEggState;
            broken[i] = originEggState;

        }

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        answer = 0;
        n = Integer.parseInt(br.readLine());
        eggs = new int[n][2];
        broken = new boolean[n];

        // 계란 입력받기
        for(int i = 0; i < n; i++){
            st = new StringTokenizer(br.readLine());
            eggs[i][0] = Integer.parseInt(st.nextToken());
            eggs[i][1] = Integer.parseInt(st.nextToken());
        }

        dfs(0,0);

        System.out.println(answer);

    }
}
