import java.io.*;
import java.util.*;

public class Main {

    /*
    26/11/28 15:25 ~ 16:30 (시간초과)
    26/12/1 8:00 ~ 9:00

    백조가 만날 수 있을 때까지 걸리는 일수 구하기

    bfs로 호수를 녹이고
    bfs로 한 L에서 다른 L로 갈 수 있는지 검사
    * */

    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};
    static int WATER = 0, ICE = 1, BIRD = 2, MELT = 3;

    static int R, C;
    static int[][] map;
    static Queue<int[]> meltQu, birdQu, nextQu;
    static boolean[][] meltVisited, birdVisited;

    public static void main(String[] args) throws IOException {
        // 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        map = new int[R][C];
		
        meltQu = new LinkedList<>();
        meltVisited = new boolean[R][C];
        birdQu = new LinkedList<>();
        birdVisited = new boolean[R][C];
        nextQu = new LinkedList<>();

        boolean firstBird = true;
        
        for(int y = 0; y < R; y++){
            String line = br.readLine();
            for(int x = 0; x < C; x++){
                char cell = line.charAt(x);

                if(cell == '.'){
                    map[y][x] = WATER;
                    meltQu.offer(new int[]{y, x});
                    meltVisited[y][x] = true;
                }
                if(cell == 'X'){
                    map[y][x] = ICE;
                    
                }
                if(cell == 'L'){
                    map[y][x] = BIRD;

					meltQu.offer(new int[]{y, x});
                    meltVisited[y][x] = true;
                    
                    if(firstBird){
                    	birdQu.offer(new int[]{y, x});
        				birdVisited[y][x] = true;

                        firstBird = false;
                    }
                }
            }
        }

        // 두 백조가 만날때까지 반복
        int day = 0;

        while (true) {
            // 백조끼리 만날 수 있으면 중지
            if (reachable(birdQu, birdVisited)) {
                break;
            }
            
            // bfs로 빙하 녹이기
            melt(meltQu, meltVisited);

            day++;
        }

        // 최소 일수 출력
        System.out.println(day);
    }

    static void melt(Queue<int[]> qu, boolean[][] visited) {
        while (!qu.isEmpty()) {
            int[] cur = qu.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur[0] + dy[i];
                int nx = cur[1] + dx[i];

                if (!inRange(ny, nx)) continue;
                if (visited[ny][nx]) continue;
                
                // 가장 처음 만난 얼음만 큐에 남기고 리턴
                if (map[ny][nx] == ICE) {
                    map[ny][nx] = MELT;
                    nextQu.offer(new int[]{ny, nx});
                    visited[ny][nx] = true;
                    continue;
                }

                qu.offer(new int[]{ny, nx});
                visited[ny][nx] = true;
            }
        }

        for(int[] n : nextQu){
            int y = n[0];
            int x = n[1];
            
            if(map[y][x] == MELT){
                map[y][x] = WATER;
            }
        }

        qu.addAll(nextQu);
        nextQu.clear();
    }

    static boolean inRange(int ny, int nx) {
        return ny >= 0 && ny < R && nx >= 0 && nx < C;
    }

    static boolean reachable(Queue<int []> qu, boolean[][] visited) {        
        while (!qu.isEmpty()) {
            int[] cur = qu.poll();

            for (int i = 0; i < 4; i++) {
                int ny = cur[0] + dy[i];
                int nx = cur[1] + dx[i];

                if (!inRange(ny, nx)) continue;
                if (visited[ny][nx]) continue;
                
                if (map[ny][nx] == ICE){
                    nextQu.offer(new int[] { ny, nx });
                    visited[ny][nx] = true;
                    continue;
                } 

                if (map[ny][nx] == BIRD) {
                    return true;
                }
                
                qu.offer(new int[]{ny, nx});
                visited[ny][nx] = true;
            }
        }

        qu.addAll(nextQu);
        nextQu.clear();

        return false;
    }
}