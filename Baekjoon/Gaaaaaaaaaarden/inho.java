import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

class Solution {
    static int N, M, G, R, spotSize;
    static int[][] MAP;
    static ArrayList<Integer> perm = new ArrayList<>();
    static ArrayList<int[]> spot = new ArrayList<>();

    int max = 0;

    public int solution(int n, int m, int g, int r, int[][] garden) {
        N = n;
        M = m;
        G = g;
        R = r;

        max = 0;
        perm.clear();
        spot.clear();

        MAP = new int[N][M];

        for (int row = 0; row < n; row++) {
            for (int c = 0; c < m; c++) {
                if (garden[row][c] == 0)
                    MAP[row][c] = -10000;
                if (garden[row][c] == 2)
                    spot.add(new int[]{row, c});
            }
        }

        spotSize = spot.size();

        for (int i = 0; i < (1 << (G + R)); i++)
            if (Integer.bitCount(i) == G)
                perm.add(i);

        a(0, 0, 0);

        return max;
    }

    public void a(int depth, int start, long visited) {
        if (depth == G + R) {
            int[][] points = new int[G + R][2];

            int idx = 0;

            for (int i = 0; i < spotSize; i++)
                if ((visited & (1L << i)) != 0)
                    points[idx++] = spot.get(i);

            for (int i = 0; i < perm.size(); i++)
                bfs(points, perm.get(i));

            return;
        }

        for (int i = start; i < spotSize; i++) {
            if (spotSize - i < G + R - depth)
                return;

            long next = visited | (1L << i);

            a(depth + 1, i + 1, next);
        }
    }

    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};

    public void bfs(int[][] points, int bitMask) {
        Queue<int[]> q = new LinkedList<>();

        int[][] map = new int[N][M];

        for (int r = 0; r < N; r++)
            for (int c = 0; c < M; c++)
                if (MAP[r][c] == -10000)
                    map[r][c] = 10000;

        for (int i = 0; i < G + R; i++) {
            int r = points[i][0];
            int c = points[i][1];

            map[r][c] = 20000;

            if ((bitMask & (1 << i)) != 0) {
                q.offer(new int[]{r, c, 1});
            } else {
                q.offer(new int[]{r, c, -1});
            }
        }

        int time = 1;
        int result = 0;

        while (!q.isEmpty()) {
            int queSize = q.size();

            for (int i = 0; i < queSize; i++) {
                int[] cur = q.poll();
                int r = cur[0];
                int c = cur[1];
                int sign = cur[2];

                if (map[r][c] == 10000)
                    continue;

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nc < 0 || nr >= N || nc >= M)
                        continue;

                    if (map[nr][nc] != 0 &&
                        map[nr][nc] != -time * sign)
                        continue;

                    if (map[nr][nc] == -time * sign) {
                        map[nr][nc] = 10000;
                        result++;
                    } else {
                        map[nr][nc] = time * sign;
                        q.offer(new int[]{nr, nc, sign});
                    }
                }
            }

            time++;
        }

        max = Math.max(result, max);
    }
}
