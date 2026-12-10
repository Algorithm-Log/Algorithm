import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        double x = Double.parseDouble(st.nextToken());
        double y = Double.parseDouble(st.nextToken());
        double c = Double.parseDouble(st.nextToken());

        // 왼쪽 건물에 닿는 높이
        double h1 = Math.sqrt(x*x);
        // 오른쪽 건물에 닿는 높이
        double h2 = Math.sqrt(y*y);

        double min = 0;
        double max = Math.min(h1, h2);
        
        while(min<max) {
            double mid = min+(max-min)/2;
            // max와 min 값 사이에 mid 값이 없을 때 종료.
            if (mid == min || mid == max) break;
            
            h1 = Math.sqrt(x*x - mid*mid);
            h2 = Math.sqrt(y*y - mid*mid);
            
            if (c/h1 + c/h2 > 1) {
                max = mid;
            }
            else {
                min = mid; // 실수이기에 mid로 남긴다.
            }
        }

        // 출력형식이 소숫점아래 3자리
        System.out.printf("%.3f%n", min);
        
    }
}

// input으로 x,y,c가 있다.
// 소수점 여섯째자리 -> double

// 피타고라스? 닮음비?