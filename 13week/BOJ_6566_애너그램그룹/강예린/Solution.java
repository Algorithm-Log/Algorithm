import java.io.*;
import java.util.*;
public class Main {


    public static void main(String[] args) throws IOException{

        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw= new BufferedWriter(new OutputStreamWriter(System.out));

        Map<String, List<String>> anigrams= new HashMap<>();

        while(true){
            String word= br.readLine();

            if(word==null) {
                break;
            }

            char[] tmp= word.toCharArray();
            Arrays.sort(tmp);
            String keyword= new String(tmp);

            if(anigrams.containsKey(keyword)){
                anigrams.get(keyword).add(word);
            } else{
                List<String> list= new ArrayList();
                list.add(word);
                anigrams.put(keyword, list);
            }

        }

        List<List<String>> answers= new ArrayList(anigrams.values());
        for(List<String> list : answers){
            // if(cnt>= 5) break;
            Collections.sort(list);
        }
        Collections.sort(answers, (l1, l2) -> {
            if (l2.size()== l1.size()) return l1.get(0).compareTo(l2.get(0));
            else return l2.size() - l1.size();
        });

        int cnt =0;

        for(List<String> list : answers){
            if(cnt>= 5) break;
            bw.write("Group of size "+ list.size()+ ": ");
            cnt++;

            String prev= "";
            for(String s: list){
                if(s.equals(prev)) continue;
                prev= s;
                bw.write(s+" ");
            }

            bw.append(".\n");
        }

        bw.flush();
        bw.close();
        br.close();

    }

}