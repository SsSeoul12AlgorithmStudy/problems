import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;
/*

소요시간 : 약 1시간 3~40분

벽 부수고 이동하기 2 + 낮밤 & stay 가능

벽 부수기 2 -> 3차원 배열 dist를 사용해 k개의 벽을 부순 상태를 기록

그렇다면 현재는 이전처럼 진행하되 낮이면 현재 자리에 머무를 필요가 없고,
밤이면 현재 자리에 머무르는 경우를 포함해서 진행하면 되지 않나?

[풀이 방법]
1. 기존 3차원 배열 dist 유지
2. 큐에 x, y, k, day를 넣어 실제 경과 시간 관리
3. day가 홀수면 낮, 짝수면 밤
4. 낮에만 벽을 부술 수 있고, 밤이면 제자리에서 대기하는 경우 추가

[고민했던 부분]
- 제자리에서 대기할 때 dist를 갱신해야 하지 않을까?
- 방문 처리 없이 큐에 삽입하면 중복 삽입이 발생하지 않을까?

[해결]
- dist는 최초 도달 거리, day는 대기 시간을 포함한 실제 경과 시간
- 이동할 때 day + 1로 거리를 계산하므로 대기 시 dist 갱신 필요 X
- 이동에 의한 중복 삽입은 기존 dist 방문 처리로 방지
- 대기는 밤에만 가능하고 대기 이후에는 낮이 되므로 반복 삽입 X
- 동일한 (x, y, k) 상태는 큐에 최대 2번 삽입됨
- 먼저 도착한 경로가 대기를 통해 낮밤을 전환할 수 있으므로 4차원 배열 필요 X

시간 복잡도: O(N * M * (K + 1))
공간 복잡도: O(N * M * (K + 1))

*/
public class Main {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());

		int[][] map = new int[N + 1][M + 1];
		for (int i = 0; i < N; i++) {
			char[] arr = br.readLine().toCharArray();
			for (int j = 0; j < M; j++) {
				map[i + 1][j + 1] = arr[j] == '0' ? 0 : 1;
			}
		}

		System.out.println(bfs(N, M, K, map));

	}

	private static int bfs(int N, int M, int K, int[][] map) {

		int[] dx = { -1, 0, 1, 0 }, dy = { 0, -1, 0, 1 };

		Queue<int[]> q = new ArrayDeque<>();

		int[][][] dist = new int[K + 1][N + 1][M + 1];
		dist[0][1][1] = 1;

		// x, y, k, dist
		q.offer(new int[] { 1, 1, 0, 1 });

		while (!q.isEmpty()) {

			int[] now = q.poll();

			int x = now[0], y = now[1], k = now[2], day = now[3];

			if (x == N && y == M) return dist[k][x][y];

			// 밤이면 현재 위치를 포함해서 시도합니다.
			if (day % 2 == 0) q.offer(new int[] { x, y, k, day + 1 });

			// 4방향
			for (int d = 0; d < 4; d++) {
				int nx = x + dx[d];
				int ny = y + dy[d];

				if (nx < 1 || ny < 1 || nx > N || ny > M) continue;

				// 벽 O
				if (map[nx][ny] == 1) {

					// 벽 부술수 있는 잔여횟수 X
					if (k + 1 > K) continue;

					// 밤
					if (day % 2 == 0) continue;

					// 방문한적 없으면
					if (dist[k + 1][nx][ny] == 0) {
						dist[k + 1][nx][ny] = day + 1;
						q.offer(new int[] { nx, ny, k + 1, day + 1 });
					}
				}
				// 벽 X
				else {
					if (dist[k][nx][ny] == 0) {
						dist[k][nx][ny] = day + 1;
						q.offer(new int[] { nx, ny, k, day + 1 });
					}
				}
			}
		}

		return -1;
	}
}
