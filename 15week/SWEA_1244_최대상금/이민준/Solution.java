import java.io.*;
import java.util.*;

public class Solution {
	static int maxCnt;
	static int maxResult;
	static List<Set<String>> list;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		int T = Integer.parseInt(br.readLine());
		for(int tc = 1; tc <= T; tc++) {
			st = new StringTokenizer(br.readLine());
			char[] num = st.nextToken().toCharArray();
			maxCnt = Integer.parseInt(st.nextToken());
			maxResult = 0;
			
			list = new ArrayList<>();
			for(int i = 0; i <= maxCnt; i++) {
				list.add(new HashSet<>());
			}
			
			dfs(0, num);
			
			sb.append('#').append(tc).append(' ').append(maxResult).append('\n');
		}
		
		System.out.print(sb.toString());
	}
	
	public static void dfs(int changeCnt, char[] num) {
		if(changeCnt > maxCnt) return;
		String str = new String(num);
		if(list.get(changeCnt).contains(str)) {
			return;
		}
		list.get(changeCnt).add(str);
		
		if(changeCnt == maxCnt) {
			// 숫자 만들기
			int iNum = Integer.parseInt(str);
			// 값 비교
			maxResult = Math.max(maxResult, iNum);
			return;
		}
		
		for(int i = 0; i < num.length-1; i++) {
			for(int j = i+1; j < num.length; j++) {
				swap(i, j, num);
				dfs(changeCnt+1, num);
				swap(i, j, num);
			}
		}
	}

	private static void swap(int idx1, int idx2, char[] num) {
		char temp = num[idx1];
		num[idx1] = num[idx2];
		num[idx2] = temp;
	}

}
