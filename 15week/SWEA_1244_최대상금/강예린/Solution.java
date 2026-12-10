import java.io.*;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;


public class Solution {

    private static int answer;
    private static Set<String> set;

    private static void changeNum(String num, int m, int cnt){
        if(cnt == m) {
            answer= Math.max(Integer.parseInt(num), answer);
            return;
        }

        // switch
        for (int i = 0; i < num.length(); i++) {
            for (int j = i+1; j < num.length(); j++) {

                char[] c= num.toCharArray();
                char tmp= c[i];
                c[i]= c[j];
                c[j]= tmp;

                String next= new String(c);

                if(set.contains(next+(cnt+1))) continue;
                else set.add(next+(cnt+1));

                changeNum(next, m, cnt+1);
            }

        }


    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        int T= Integer.parseInt(br.readLine());
        StringTokenizer st;
        StringBuilder sb= new StringBuilder();

        for (int t = 1; t <= T; t++) {
            answer= 0;
            set= new HashSet<>();
            st= new StringTokenizer(br.readLine());
            String num= st.nextToken();
            int m= Integer.parseInt(st.nextToken());

            changeNum(num, m, 0);
            sb.append("#").append(t).append(" ").append(answer).append("\n");
        }

        bw.write(sb.toString());
        bw.flush();
        br.close();
        bw.close();

    }
}
