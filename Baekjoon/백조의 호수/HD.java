// 자동 포함: java.util.*, java.io.*
/*

소요시간 : 2시간 초과

백조 2마리가 만나는 시간이 며칠 뒤인지 구하기

pond[][] : 몇일에 녹는지 숫자가 적힌 2차원 배열
dist[][] : 백조가 갈수있는 일자가 적힌 2차원 배열

풀이 방법
- 얼음을 날짜 별로 사라지는 숫자로 표기하기
- 녹일 필요없이 bfs로 백조1 -> 백조2 가는 길에 최대 날짜를 포함해서 갱신해가며 탐색

1. 물 = 0, 빙판 = 1 ~ N, 백조 = -1
	1-1. 물 위치만 거리 0 으로 r, c값을 함께 넣은 Q 만들기
2. 물 위치 들어있는 Q를 비우면서 pond 채우기(가장 빨리 녹는날짜 구하기)
3. 백조1의 위치(r,c)와 최소날짜(minDist)를 Q에 넣어 낮은날로 갱신 - 
	3-1. dist[][] Integer Max 값으로 초기화하고 시작
    3-2. minDist는 pond[nr][nc]와 비교하며 큰값으로 갱신
    3-3. dist[nr][nc]이 minDist보다 클때만 minDist로 갱신해서 최소값 갖기

+ 백조를 물이랑 구분할 필요 x 
+ 마지막 bfs에서 백조1 -> 백조2만 찾도록 갱신 더 낮은 경우만

[1] 메모리 초과
- [day][r][c] visit 배열로 표기해서 구분했는데 메모리 초과남

[2] 통과
*/
class Solution {

    int R, C, sr, sc, tr, tc;
    int[][] wb, pond, dist;
    Queue<int[]> q;
    int[] dr = { -1, 0, 1, 0 }, dc = { 0, -1, 0, 1 };
    
    public int solution(int r, int c, char[][] board) {

        R = r;
        C = c;

        makePond(board);

        makePond2();

        makeDist();
        
        return dist[tr][tc];
    }

    private void makeDist() {
        sr = wb[0][0];
        sc = wb[0][1];
        tr = wb[1][0];
        tc = wb[1][1];

        dist = new int[R][C];

        for(int i = 0; i < R; i++) Arrays.fill(dist[i], Integer.MAX_VALUE);
        dist[sr][sc] = 0;
        q.offer(new int[]{ sr, sc, 0 });

        while(!q.isEmpty()) {

            int[] now = q.poll();
            int r = now[0], c = now[1];

            // 이 녀석 여부에 따라 약 2배 차이
            if(dist[r][c] < now[2]) continue;

            for(int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr < 0 || nc < 0 || nr >= R || nc >= C) continue;
                
                int minDist = Math.max(pond[nr][nc], now[2]);
                
                if(dist[nr][nc] <= minDist) continue;
                dist[nr][nc] = minDist;
                
                if(nr == tr && nc == tc) continue;
                q.offer(new int[]{ nr, nc, minDist });
            }
        }
    }

    // 빙판 부분 숫자 만들기
    private void makePond2() {

        while(!q.isEmpty()) {

            int[] now = q.poll();

            int nd = now[2] + 1;

            for(int d = 0; d < 4; d++) {
                int nr = now[0] + dr[d];
                int nc = now[1] + dc[d];

                if(nr < 0 || nc < 0 || nr >= R || nc >= C) continue;

                if(nd >= pond[nr][nc]) continue;

                pond[nr][nc] = nd;
                q.offer(new int[]{ nr, nc, nd });
            }
        }
    }

    private void makePond(char[][] board) {
        pond = new int[R][C];
        wb = new int[2][2];
        int wi = 0;
        q = new ArrayDeque<>();
        
        for(int i = 0; i < R; i++) {
            for(int j = 0; j < C; j++) {
                if(board[i][j] == 'L') {
                    wb[wi][0] = i;
                    wb[wi][1] = j;
                    wi++;

                    q.offer(new int[]{ i, j, 0 });
                } else if(board[i][j] == '.') {
                    q.offer(new int[]{ i, j, 0 });
                } else {
                    pond[i][j] = Integer.MAX_VALUE;
                }
            }
        }
    }
}
