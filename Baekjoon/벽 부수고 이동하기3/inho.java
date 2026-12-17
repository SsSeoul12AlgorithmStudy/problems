
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    static int[] dr = new int[]{0, 1, 0, -1};
    static int[] dc = new int[]{1, 0, -1, 0};
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        boolean[][] map = new boolean[N][M];
        for(int i = 0 ;i < N; i++){
            String s = br.readLine();
            for(int j = 0; j < M; j++)
                map[i][j] = s.charAt(j) - '0' == 1;
        }
        boolean[][][] visited = new boolean[K + 1][N][M];
        visited[0][0][0] = true;
        
        Queue<int[]>[] que = new ArrayDeque[3];
        for(int i = 0; i < 3; i ++)
            que[i] = new ArrayDeque<>();
        que[0].add(new int[]{0, 0, 0, 0});

        int dist = 0;
        while(!(que[0].isEmpty() && que[1].isEmpty() && que[2].isEmpty())){
            int queNum = dist % 3;
            while(!(que[queNum].isEmpty())){
                int[] cur = que[queNum].poll();
                int r = cur[0];
                int c = cur[1];
                int breakCnt = cur[2];
                int prevDirection = cur[3] ^ 2; //직전 이동 방향 정반대 방향(돌아가는 방향)은 배제

                if(r == N - 1 && c == M - 1){
                    System.out.println(dist + 1);
                    return;
                }
                for(int d = 0; d < 4; d++){
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if(d == prevDirection || nr < 0 || nc < 0 || nr >= N || nc >= M) continue;
                    int nextBreakCnt = breakCnt;
                    boolean isWall = map[nr][nc];
                    if(isWall && ++nextBreakCnt > K) continue;
                    if(visited[nextBreakCnt][nr][nc]) continue;

                    int nextDist = dist + 1;
                    if(isWall)
                        nextDist += dist & 1;

                    visited[nextBreakCnt][nr][nc] = true;
                    que[nextDist % 3].add(new int[]{nr, nc, nextBreakCnt, d});
                }
            }
            dist++;
        }
        System.out.println("-1");
        
    }
}

/*
    추가된 것 : dist가 홀수일 땐 낮임. 벽을 부술 수 있음.
    즉, dist % 2 == 0이 되는 경우만 가능하다.
    벽을 부술 땐 2를 더하고 >> << 하면? 자동.
*/