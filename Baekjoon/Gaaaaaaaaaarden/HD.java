/*

소요시간: 약 2시간

문제: 배양액 (R+G)개를 전부 사용하여 피울 수 있는 꽃의 최대 수 구하기

정원 격자
- 2 <= N, M <= 50
- N * M <= 2,500

배양액
- 1<= R,G <= 5

garden[i][j] = 2 -> 배양액 뿌릴 수 o && 전파 o
garden[i][j] = 1 -> 배양액 뿌릴 수 x && 전파 o
garden[i][j] = 0 -> 배양액 뿌릴 수 x && 전파 x 

초록 & 빨강 동일시간에 도달한 땅 -> 개화
개화 이후엔 전파 x

[풀이 방법]
1. 조합구하기 -> garden[i][j] == 2 인 곳 기준 g=2 / r=1로 취급해서 넣어보기 
2. 구한 조합 gr[]에 대해서 bfs 수행

동시다발? 로 가야할듯...

서로다른 배양액이 존재할때에 대해 개화여부를 판단하는 조건문이 좀 어려웠음.

*/

class Solution {

    int N, M, G, R, max;
    int[][] garden;
    int[] dx = { -1, 0, 1, 0 }, dy = { 0, -1, 0, 1 };
    HashMap<Integer, int[]> points;
    int[] gr;
    
    
    public int solution(int n, int m, int g, int r, int[][] garden) {

        init(n, m, g, r, garden);

        comb(0, g, r);
        
        return max;
    }

    private void bfs() {

        // 현재 gr[] 을 토대로 bfs 진행
        Queue<int[]> q = new ArrayDeque<>();
        int[][] dist = new int[N][M];
        int[][] color = new int[N][M];
        for(int i = 0; i < gr.length; i++) {
            if(gr[i] == 0) continue;

            int[] p = points.get(i);
            int x = p[0], y = p[1];
            
            color[x][y] = gr[i];
            
            q.offer(new int[]{ x, y });
        }

        int bloom = 0;
        while(!q.isEmpty()) {
            int[] now = q.poll();

            int x = now[0], y = now[1];

            if(color[x][y] == 3) continue;

            for(int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];

                if(nx < 0 || ny < 0 || nx >= N || ny >= M) continue;

                // 호수 무시
                if(garden[nx][ny] == 0) continue;
                
                // 방문한 적 없는 위치
				        if(color[nx][ny] == 0) {
    				      color[nx][ny] = color[x][y];
    				      dist[nx][ny] = dist[x][y] + 1;
    				      q.offer(new int[]{nx, ny});
				        }
				        // 서로 다른 배양액이 동시에 도착한 위치 -> 여기서 막혔음.
				        else if(color[nx][ny] != 3 && color[nx][ny] != color[x][y] && dist[nx][ny] == dist[x][y] + 1) {
    				      color[nx][ny] = 3;
    				      bloom++;
				        }
            }
        }

        max = Math.max(bloom, max);
    }


    private void comb(int depth, int g, int r) {

        if(g == 0 && r == 0) {
            // bfs 수행
            bfs();
            return;
        }

        for(int i = depth; i < gr.length; i++) {
            if(gr[i] != 0) continue;

            if(g > 0) {
            	gr[i] = 2;
            	comb(i + 1, g - 1, r);
            }

            if(r > 0) {
              gr[i] = 1;
            	comb(i + 1, g, r - 1);
            }

            gr[i] = 0;
        }
    }

    private void init(int n, int m, int g, int r, int[][] garden) {
        N = n;
        M = m;
        G = g;
        R = r;

        points = new HashMap<>();
        int id = 0;
        this.garden = new int[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                this.garden[i][j] = garden[i][j];
                
                if(garden[i][j] == 2) {
                    points.put(id++, new int[]{ i, j });
                }
            }
        }

        gr = new int[id];

        max = 0;
    }
}
