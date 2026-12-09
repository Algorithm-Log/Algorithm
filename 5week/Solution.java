import java.util.*;
import java.io.*;

public class Solution {
    public static void main(String[] args) throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        double a = Double.parseDouble(st.nextToken());
        double b = Double.parseDouble(st.nextToken());
        double c = Double.parseDouble(st.nextToken());

        double lt = 0;
        double rt = Math.min(a,b);

        double answer = 0;

        while(rt - lt > 0.0001){
            double w = (lt+rt) / 2;

            double hx = Math.sqrt((a * a) - (w*w));
            double hy = Math.sqrt((b * b) - (w*w));
            double hc = (hx*hy) / (hx + hy);
            if(hc > c){
                lt = w;
            }
            else if(hc < c){
                rt = w;
            }
            else if(hc == c){
                answer = w;
                System.out.println(answer);
                return;
            }
        }
        answer = (lt + rt) / 2;
        System.out.println(answer);
    }
}