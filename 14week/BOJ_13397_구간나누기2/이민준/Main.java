import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int[] arr = new int[N];
		st = new StringTokenizer(br.readLine());
		
		// 배열에서 나올 수 있는 최대 점수를 얻기 위해서 입력 구간에서 구하기
		int min, max;
		min = 10001; // 원소값 최대 10,000임
		max = 0; // 원소값 최소 1임
		for(int i = 0; i < N; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
		}
		
		int left = 0;
		int right = max - min; // 최대로 나올 수 있는 점수를 초기 right로 저장

		while (left <= right) {
		    int mid = (left + right) / 2;

		    int cnt = 1; // arr[0]으로 첫 구간 시작
		    int areaMin = arr[0];
		    int areaMax = arr[0];

		    for (int i = 1; i < N; i++) {
		        areaMin = Math.min(areaMin, arr[i]);
		        areaMax = Math.max(areaMax, arr[i]);

		        // 현재 설정된 구간의 점수가 설정한 최대 제한 점수(mid)를 넘는지 확인
		        if (areaMax - areaMin > mid) {
		        	// 넘는다면 구간 나누기
		            cnt++;
		            areaMin = arr[i];
		            areaMax = arr[i];
		        }
		    }

		    if (cnt <= M) {
		        right = mid - 1; // 가능하니 더 작은 제한도 검사
		    } else {
		        left = mid + 1; // 실패했으니 제한을 높임
		    }
		}

		System.out.print(left);
	}
}