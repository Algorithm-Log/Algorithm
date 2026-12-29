import java.util.*;

class Solution {
    static List<Integer>[] graph;
    
    public boolean solution(int n, int[][] path, int[][] order) {
        boolean answer = true;
        // List<Integer>[] graph : 그래프
        graph = new ArrayList[n];
        // boolean[] canVisit : 해당 노드 방문 가능한지 저장
        boolean[] canVisit = new boolean[n];
        Arrays.fill(canVisit, true);
        // boolean[] waiting : canVisit가 false인 상태로 방문한 이력이 있는지
        boolean[] waiting = new boolean[n];
        // boolean[] visited : 노드 방문 여부 저장
        boolean[] visited = new boolean[n];
        // int[] after : order 값을 순회해서 찾지 않게 하기 위해 인덱스로 출발지, 다음 방문해야하는 값 저장
        int[] after = new int[n];
        // after 초기화
        Arrays.fill(after, -1);
        
        // 기본 값 세팅
        for (int i = 0; i < order.length; i++) {
            int start = order[i][0];
            int end = order[i][1];
            canVisit[end] = false;
            after[start] = end;
        }
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        // 그래프 초기화
        makeGraph(path);
        
        // 방문 관리 queue
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);
        // 1. 큐가 다 빌때까지 반복
        while(!queue.isEmpty()) {
            // 2. 큐에서 값 하나 꺼낸다.
            int cur = queue.poll();
            // 3. 꺼낸 값이 지금 방문 가능한 상태인지 확인
            if (canVisit[cur]) {
                // 3-1. 가능하다면, 지금 큐에 꺼낸 노드가 order[0]에 있는 값인지
                if (after[cur] != -1) {
                    // 3-1-1 order[0]에 있는 값이라면, order[1]의 canVisit 값이 false 인지 확인
                    if (!canVisit[after[cur]]) {
                        // 3-1-1-1. false라면 canVisit 값을 true로
                        canVisit[after[cur]] = true;
                        // 3-1-1-2. 이때, waiting[order[1]]의 값이 true라면 order[1] 값을 queue에 넣는다. (order[1]에 방문 가능하지만, 앞서서 order 때문에 방문이 안된 것이기 때문)
                        if (waiting[after[cur]]) {
                            queue.offer(after[cur]);
                            // 3-1-1-3. waiting[order[1]]을 false로 변환
                            waiting[after[cur]] = false;
                        }
                    }
                }
                // 3-1-2. visited가 false인지 확인한 후 지금 방문 노드를 visited true로 바꾸고 연결된 노드들 queue에 집어넣음
                if (!visited[cur]) {
                    visited[cur] = true;
                    int length = graph[cur].size();
                    // 연결된 노드들 큐에 집어넣음
                    for (int i = 0; i < length; i++) {
                        int node = graph[cur].get(i);
                        queue.offer(node);
                    }
                }
            }
            // 3-2. 가능하지 않다면
            if (!waiting[cur]) {
                waiting[cur] = true;
            }
        }
        // 반복문 종료 후 방문한 노드의 개수가 n보다 작다면 false 반환
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i]) count++;
        }
        
        if (count < n) answer = false;

        return answer;
    }
    
    static void makeGraph(int[][] path) {
        int length = path.length;
        for (int i = 0; i < length; i++) {
            graph[path[i][0]].add(path[i][1]);
            graph[path[i][1]].add(path[i][0]);
        }
    }
}

/*
1. 문제 읽기

2. 문제 재정의
방문이 안되는 노드가 순환되었을 시, false 반환

3. 제약조건 분석
O(n)으로 시간 복잡도를 끊어야 한다.

4. 해결방법 설계
List<Integer>[] graph : 그래프
boolean[] canVisit : 해당 노드 방문 가능한지 저장
boolean[] waiting : canVisit가 false인 상태로 방문한 이력이 있는지
boolean[] visited : 노드 방문 여부 저장
int[] after : order 값을 순회해서 찾지 않게 하기 위해 인덱스로 출발지, 다음 방문해야하는 값 저장

0번 노드를 큐에 집어넣는다.

1. 큐가 다 빌때까지 반복
2. 큐에서 값 하나 꺼낸다.
3. 꺼낸 값이 지금 방문 가능한 상태인지 확인
    3-1. 가능하다면, 지금 큐에 꺼낸 노드가 order[0]에 있는 값인지
        3-1-1 order[0]에 있는 값이라면, order[1]의 canVisit 값이 false 인지 확인
            3-1-1-1. false라면 canVisit 값을 true로
            3-1-1-2. 이때, waiting[order[1]]의 값이 true라면 order[1] 값을 queue에 넣는다. (order[1]에 방문 가능하지만, 앞서서 order 때문에 방문이 안된 것이기 때문)
            3-1-1-3. waiting[order[1]]을 false로 변환
        3-1-2. visited가 false인지 확인한 후 지금 방문 노드를 visited true로 바꾸고 연결된 노드들 queue에 집어넣음
    3-2. 가능하지 않다면
        3-2-1. 이전에 똑같은 노드 방문했었는지 체크
            3-2-1-1 첫 방문이면 waiting을 true로 변경
            // 3-2-1-2 똑같은 노드 방문한 이력이 있다면(waiting가 true) 그대로 결과값에 false 넣고, 반복 종료
        // 3-2-2. 그대로 다시 queue에 넣음

반복문 종료 후 방문한 노드의 개수가 n보다 작다면 false 반환

5. 설계검증
6. 코드 구현
7. 제출 및 디버깅


*/