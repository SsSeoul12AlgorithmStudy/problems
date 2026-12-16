import java.io.*;
import java.util.*;

public class Main {
    /*
    26/12/16 13:17 ~  

    벽을 최대 K개 부수고 이동할 수 있을 때, 시작점에서 도착점까의 최단거리를 구하는 함수를 구현

    최단경로로 격자를 탐색하려면 bfs가 적당
	
    근데 벽을 최대 K개까지 부술 수 있다
    - 각 칸마다 i개의 벽을 뚫고 왔을 때 최단경로를 구할 수 있다
    - dist[y][x][i] = min(dist[ny][nx][i - 1])

    시간복잡도는 약 O((N * M) * K) 정도 
	
    */

	static int N, M, K;
	static int[][] map;
    static int[] dy = { -1, 0, 1, 0 };
    static int[] dx = { 0, 1, 0, -1 };
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 입력 처리
		String line = br.readLine();
        String[] token = line.split(" ");
        
       	N = Integer.parseInt(token[0]);
        M = Integer.parseInt(token[1]);
        K = Integer.parseInt(token[2]);

        map = new int[N][M];
        for(int i = 0; i < N; i++){
            line = br.readLine();

            for(int j = 0; j < M; j++){
                map[i][j] = line.charAt(j) - '0';
            }
        }

        // bfs로 최단경로 구하기
		Queue<int []> qu = new LinkedList<>();
        int[][][] visited = new int[N][M][K + 1];

        for(int i = 0; i < N; i++){
            for(int j = 0; j < M; j++){
                Arrays.fill(visited[i][j], Integer.MAX_VALUE);
            }
        }
		
        qu.offer(new int[] { 0, 0, 0 });
		visited[0][0][0] = 1;

        while(!qu.isEmpty()){
            int[] cur = qu.poll();
            
            int y = cur[0];
            int x = cur[1];
            int broken = cur[2];
            
            for(int i = 0; i < 4; i++){
				int ny = y + dy[i];
                int nx = x + dx[i];

                if(!inRange(ny, nx)) continue;

            	if(map[ny][nx] == 0){
                    if(broken > K) continue;
                    if(visited[ny][nx][broken] != Integer.MAX_VALUE) continue;
                    
                    visited[ny][nx][broken] = visited[y][x][broken] + 1;
                    qu.offer(new int[] { ny, nx, broken });
                }

                if(map[ny][nx] == 1){
                    if(broken + 1 > K) continue;

                    // visited에 처음 적힌 값이 최솟값이라는 확신하는 이유는?
                    
                    if(visited[ny][nx][broken + 1] != Integer.MAX_VALUE) continue;
                    
                    visited[ny][nx][broken + 1] = visited[y][x][broken] + 1;
                    qu.offer(new int[] { ny, nx, broken + 1 });
                }
            }
        }

        // 도착지점에서 가장 작은 최단경로 출력
        int answer = Integer.MAX_VALUE;

        for(int i = 0; i <= K; i++){
            answer = Math.min(answer, visited[N - 1][M - 1][i]);
        }

        if(answer == Integer.MAX_VALUE){
            answer = -1;
        }
        
        System.out.println(answer);
    }

    static boolean inRange(int ny, int nx){
        return ny >= 0 && ny < N && nx >= 0 && nx < M;
    }
}