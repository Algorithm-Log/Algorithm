import java.io.*;
import java.util.*;

public class Main {
    private static int[] powers, weights;
    private static int answer;

    private static void breakEggs(int n, int left){

        if(left>= n) {

            // 현재 깨진 계란 수 업데이트
            int cnt= 0;
            for(int power: powers){
                if(power<= 0) cnt ++;
            }

            answer= Math.max(answer, cnt);
            return;
        }

        if (powers[left] <= 0) {
            breakEggs(n, left + 1);
            return;
        }



        int lpower= powers[left];
        boolean hit= false;
        for (int i= 0; i< n; i++){
            if(powers[i]<= 0 || left ==i) continue;
            hit = true;
            int rpower= powers[i];

            powers[i] -= weights[left];
            powers[left] -= weights[i];

            breakEggs(n, left+1);

            // 백트래킹 상태 원상복구
            powers[i]= rpower;
            powers[left]= lpower;

        }

        if(!hit) breakEggs(n, left+1);

    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int n= Integer.parseInt(br.readLine());
        StringTokenizer st;
        powers= new int[n];
        weights= new int[n];
        answer= 0;

        for(int i= 0; i< n; i++){
            st= new StringTokenizer(br.readLine());
            powers[i]= Integer.parseInt(st.nextToken());
            weights[i]= Integer.parseInt(st.nextToken());
        }

        breakEggs(n, 0);

        bw.write(String.valueOf(answer));
        bw.flush();

    }
}