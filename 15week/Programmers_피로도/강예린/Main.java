import java.io.*;
import java.util.*;

public class Main {
    private static int[] choice;
    private static int[][] distances;
    private static int hsize, csize, m, answer;

    private static void findMin(int start, int depth){
        if(depth>= m){
            cityDistance();
            return;
        }


        for(int i= start; i< csize; i++){

            // 이번거 고른거
            choice[depth]= i;
            findMin(i+1, depth+1);

        }
    }

    private static void cityDistance(){
        int total= 0;
        for(int i= 0; i< hsize; i++){
            int min= Integer.MAX_VALUE;
            for(int j: choice){
                min= Math.min(distances[i][j], min);
            }

            total+= min;
        }

        answer= Math.min(answer, total);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));


        // 각 집에서 치킨집까지의 거리 배열 l * k
        // k중 m개 조합

        StringTokenizer st= new StringTokenizer(br.readLine());
        answer= Integer.MAX_VALUE;

        int n= Integer.parseInt(st.nextToken());
        m= Integer.parseInt(st.nextToken());

        List<int[]> houses= new ArrayList<>();
        List<int[]> chickens= new ArrayList<>();

        for(int i= 0; i< n; i++){
            st= new StringTokenizer(br.readLine());
            for(int j=0; j< n; j++){
                int tmp= Integer.parseInt(st.nextToken());

                if(tmp==1) houses.add(new int[]{i, j});
                if(tmp==2) chickens.add(new int[]{i, j});
            }

        }
        hsize= houses.size();
        csize= chickens.size();
        choice= new int[m];
        distances= new int [hsize][csize];

        // 치킨거리 배열 만들기
        for(int i= 0; i< hsize; i++){
            int[] house= houses.get(i);
            for(int j=0; j< csize; j++){
                int[] chicken= chickens.get(j);

                int distance= Math.abs(house[0]-chicken[0])+ Math.abs(house[1]-chicken[1]);
                distances[i][j]= distance;
            }
        }

        findMin(0,0);
        bw.write(String.valueOf(answer));
        bw.flush();
        bw.close();
        br.close();

    }
}