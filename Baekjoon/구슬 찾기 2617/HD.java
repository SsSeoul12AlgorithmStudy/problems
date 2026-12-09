/*

소요시간 : 1시간 초과

중간 구슬이 될수없는 구슬의 수 구하기

1 <= N <= 99

[풀이접근]
- 구슬 간 관계를 그래프로 표현
- 각 구슬에서 보다 큰 구슬, 작은 구슬에 대해서
- 큰 구슬 방향이라면 큰 구슬방향으로만 탐색하도록, 
	- 작은 구슬이면 작은 구슬방향으로만, 큰방향이면 큰 구슬 방향만
- 해당 구슬별로 위 아래가 똑같으면 가능성 있음.? 검증이 필요하긴 할듯

1차 실패
- 방문처리 위치를 잘못생각함

2차 실패
- 중간구슬이 못되는 조건 잘못작성

3차 실패
- 탐색할 구슬 기준 직결된 구슬관계도에서 방문처리를 안함

4차 성공
*/

class Solution {

    ArrayList<int[]>[] graph;
    int N, M, result, mid;
    
    public int solution(int n, int m, int[][] pairs) {
        
        init(n, m, pairs);

        for(int i = 1; i <= N; i++) {
            bfs(i);
        }
        
        return result;
    }

    private void bfs(int node) {

        boolean[] visited = new boolean[N + 1];
        visited[node] = true;
        
        int low = 0;
        int high = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for(int[] g : graph[node]) {

            // 3차 실패 원인
            if(visited[g[0]]) continue;
            
            q.offer(g);
            visited[g[0]] = true;
            if(g[1] == 0) {
                low++;
            } else {
                high++;
            }
		}

        while(!q.isEmpty()) {

            int[] now = q.poll();
            int num = now[0], dir = now[1];

            // 1차 실패 방문위치

            for(int[] g : graph[num]) {
                
                if(g[1] != dir) continue;
                
                if(visited[g[0]]) continue;
                
                visited[g[0]] = true;
                q.offer(g);
                
                if(dir == 0) {
                    low++;
                } else {
                    high++;
                }
            }
        }

        // 2차 실패 low <= mid로 잘못적음
        if(high >= mid || low >= mid) result++;
    }

    private void init(int n, int m, int[][] pairs) {

        N = n;
        M = m;
        mid = (N + 1) / 2;

        graph = new ArrayList[N + 1];
        for(int i = 1; i <= N; i++) graph[i] = new ArrayList<>();

        for(int[] pair : pairs) {
            int high = pair[0];
            int low = pair[1];

            graph[high].add(new int[]{ low, 0 });
            graph[low].add(new int[]{ high, 1 });
        }
    }
}
