import java.io.*;
import java.util.*;


class Solution {
    static int res;
    static boolean[] visited;
    static int[][] dungeonsArr;
    public int solution(int k, int[][] dungeons) {

        // 변수 초기화 부분
        res=0;
        visited= new boolean[dungeons.length];
        dungeonsArr=dungeons;

        // 순열 생성을위한 재귀 호출
        dfs(0,k,dungeons.length);

        int answer = res;
        return answer;

    }

    void dfs(int depth,int hp,int dungeonsLength){
        //depth = 재귀의깊이,현재까지 탐헌한 던전갯수
        //hp = 현재 피로도
        //dungeonsLength = 주어지는 던전의 총갯수

        //재귀 종료조건
        if(depth==dungeonsLength){
            res = Math.max(res,depth);
            return;
        }

        for(int i=0;i<dungeonsLength;i++){
            if(visited[i]) continue;

            // 내가 이 던전을 탐험이 가능한지 검사

            //최소피로도를 만족하는지
            if(dungeonsArr[i][0]>hp){// 내 피로도가 최소피로도 보다 작다면 현재까지 탐사한 던전갯수로 res와 비교후 갱신 return
                res = Math.max(res,depth);
                continue;
            }

            visited[i]=true;
            dfs(depth+1,hp-dungeonsArr[i][1],dungeonsLength);
            visited[i]=false;

        }
    }
}