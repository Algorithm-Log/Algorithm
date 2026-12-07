import java.io.*;
import java.util.*;

public class Main {

    
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String line;
        while( (line = br.readLine() )!= null){
            
            line= line.trim();
            if(line.isEmpty()) continue;

            StringTokenizer st = new StringTokenizer(line);

            Double x = Double.parseDouble(st.nextToken()); //사다리 길이
            Double y = Double.parseDouble(st.nextToken()); //사다리 길이
            Double c = Double.parseDouble(st.nextToken()); //사다리 의 교차점 높이

            Double res=0.0;
            Double start=0.0;

            Double middle;// 구해야할 빌딩 사이의 거리
            Double end=Math.min(x,y); // 사다리 2개 중에 제일 작은 사다리 보다는 빌딩 사이 거리가 작아야함

            while(start<end){
                middle= start+(end-start)/2;

                // h1 = 루트 x제곱 - w제곱
                double h1 =  Math.sqrt(Math.pow(x,2)-Math.pow(middle,2)) ;
                // h2 = 루트 y제곱 - w제곱
                double h2 =  Math.sqrt(Math.pow(y,2)-Math.pow(middle,2)) ;
                
                double tempc = (h1*h2)/(h1+h2);

                //w 값에 따라 나온 높이 c가 오차범위 를 만족한 높이 일때
                if(tempc  <= c +0.001 && tempc >= c-0.001){
                    res=middle;
                    break;
                }

                //c와 목표값 middle 은 반비례
                if(tempc >c){
                    //c를 줄여야하니 middle 값 증가

                    start=middle; //실수 에서의 이분탐색이라 middle+1 이 아니라 middle 을 넣어줘야함
                }else if (tempc < c){
                    //c를 늘려야 middle 값 감소

                    end=middle; //실수 에서의 이분탐색이라 middle-1 이 아니라 middle 을 넣어줘야함
                }
            }

            sb.append(String.format("%.3f", res));// 소수점 3자리까지 출력을 위해서

            
        }
        System.out.println(sb);
    }

    

}