import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        String line;

        while ((line = br.readLine()) != null){

            int x= Integer.parseInt(line)* 10000000;
            int n= Integer.parseInt(br.readLine());

            int[] legos= new int[n];
            for(int i=0; i< n; i++){
                legos[i] = Integer.parseInt(br.readLine());
            }

            Arrays.sort(legos);
            int start= 0;
            int end= n-1;

            String complete= "danger";

            while(start< end){
                int sum= legos[start] + legos[end];
                if(sum == x) {
                    complete = "yes";
                    break;
                }
                if(sum < x) start ++;
                else end --;
            }

            if(complete.equals("yes")) {
                bw.write(complete+" "+ legos[start]+ " "+legos[end]+"\n");
            } else bw.write(complete+"\n");


        }

        bw.flush();
        bw.close();
        br.close();

    }
}