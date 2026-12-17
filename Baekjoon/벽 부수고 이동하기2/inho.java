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
        
        Queue<int[]> que = new ArrayDeque();
        que.add(new int[]{0, 0, 1, 0, 0});
        while(!que.isEmpty()){
            int[] cur = que.poll();
            int r = cur[0];
            int c = cur[1];
            int dist = cur[2];
            int breakCnt = cur[3];
            int prevDirection = cur[4] ^ 2; //직전 이동 방향 정반대 방향(돌아가는 방향)은 배제

            if(r == N - 1 && c == M - 1){
                output = "" + dist;
                return;
            }
            for(int d = 0; d < 4; d++){
                int nr = r + dr[d];
                int nc = c + dc[d];
                if(d == prevDirection || nr < 0 || nc < 0 || nr >= N || nc >= M) continue;
                int nextBreakCnt = breakCnt;
                if(map[nr][nc] && ++nextBreakCnt > K) continue;
                if(visited[nextBreakCnt][nr][nc]) continue;
                visited[nextBreakCnt][nr][nc] = true;
                que.add(new int[]{nr, nc, dist + 1, nextBreakCnt, d});
            }
        }
        System.out.println("-1");
        
    }
}