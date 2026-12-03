import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st= new StringTokenizer(br.readLine());
        int n= Integer.parseInt(st.nextToken());
        int m= Integer.parseInt(st.nextToken());

        int[] arr= new int[n];
        st= new StringTokenizer(br.readLine());

        int min= Integer.MAX_VALUE;
        int max= Integer.MIN_VALUE;

        for(int i=0; i< n; i++) {
            arr[i]= Integer.parseInt(st.nextToken());
            min= Math.min(min, arr[i]);
            max= Math.max(max, arr[i]);
        }

        // 최대 최소 차이 최소 0 원소 1개이거나 같은거 여러개
        int left= 0;
        // 최대 전체 최대 - 최소
        int right= max-min;

        while(left <= right){
            int mid= (left+right)/2;

            min= Integer.MAX_VALUE;
            max= Integer.MIN_VALUE;

            int cnt=1;

            for(int i=0; i< n; i++) {
                min= Math.min(min, arr[i]);
                max= Math.max(max, arr[i]);

                if(max- min> mid){
                    cnt ++;
                    min= arr[i];
                    max= arr[i];
                }
            }

            if(cnt <= m) right --;
            else left++;

        }

        bw.write(String.valueOf(right+1));
        bw.flush();
        bw.close();
        br.close();
    }
}