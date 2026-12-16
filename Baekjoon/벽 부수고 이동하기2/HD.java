/*

소요시간: 약 60 + 20분

k번 이내 벽을 부수거나 말거나 (N,N)에 도달할 수 있는 최단거리를 구하기

[풀이방법]
1. 벽을 부순 횟수를 포함한 3차원 배열 이용
2. (x, y, k) 를 갖고 bfs

1차시도 - 틀렸습니다.
원인 - 벽을 부술때 방문처리 조건문 또한 부수지않은 k에 대해서 방문여부 체크함
    + dist를 왜 같이 중간에 갖고 bfs돌렸는지 모르겠네

2차시도 - 성공

*/
class Solution {

    int[][] map;
    int[][][] dist;
    
    public int solution(int n, int m, int k, char[][] board) {

        init(n, m, k, board);
        
        return bfs(n, m, k);
    }

    private void init(int n, int m, int k, char[][] board) {
        map = new int[n + 1][m + 1];
        dist = new int[k + 1][n + 1][m + 1];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                map[i + 1][j + 1] = board[i][j] == '1' ? 1 : 0;
            }
        }

        for(int i = 0; i <= k; i++) {
            dist[i][1][1] = 1;
        }
    }

    private int bfs(int N, int M, int K) {

        int[] dx = { -1, 0, 1, 0 }, dy = { 0, -1, 0, 1 };

    	Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{ 1, 1, 0 });

        while(!q.isEmpty()) {

            int[] now = q.poll();
            int x = now[0], y = now[1], k = now[2];

            if(x == N && y == M) return dist[k][x][y];

            for(int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(nx < 1 || ny < 1 || nx > N || ny > M) continue;

                // 벽 X
                if(map[nx][ny] == 0) {
                    if(dist[k][nx][ny] > 0) continue;

                    dist[k][nx][ny] = dist[k][x][y] + 1;
                    q.offer(new int[]{ nx, ny, k });
                }
                // 벽 O
                else {
                    if(k + 1 > K || dist[k + 1][nx][ny] > 0) continue;

                    dist[k + 1][nx][ny] = dist[k][x][y] + 1;
                    q.offer(new int[]{ nx, ny, k + 1 });
                }
            }
        }

        return -1;
    } 
}
