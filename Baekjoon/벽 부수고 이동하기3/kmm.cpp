#include <bits/stdc++.h>
using namespace std;

//N×M 격자에서 0은 빈칸, 1은 벽
//(1,1)에서 (N,M)까지 가는 최단 경로
//시작 칸과 도착 칸도 개수에 넣음
//벽은 최대 K개까지 가능
// 한 번 움직일 때마다 낮과 밤이 바뀜
//벽은 낮에만 부술 수 있음
//제자리에 머물기 가능, 대신 한칸으로 카운트

int N, M, K;
char board[1000][1001];
bool visited[1000][1000][11];  // [행][열][부순 벽 개수]

struct State {
    short r, c;
    char k;
};

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    cin >> N >> M >> K;
    for (int i = 0; i < N; i++) cin >> board[i];

    const int dr[4] = {-1, 1, 0, 0};
    const int dc[4] = {0, 0, -1, 1};

    queue<State> q;
    q.push({0, 0, 0});
    visited[0][0][0] = true;

    int dist = 1;  // 시작 칸도 카운트
    while (!q.empty()) {
        bool isDay = (dist % 2 == 1);  // dist가 홀수일시 낮
        int sz = q.size();

        while (sz--) {
            State cur = q.front();
            q.pop();
            int r = cur.r, c = cur.c, k = cur.k;

            if (r == N - 1 && c == M - 1) {
                cout << dist << '\n';
                return 0;
            }

            bool needStay = false;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr < 0 || nr >= N || nc < 0 || nc >= M) continue;

                //단순 이동
                if (board[nr][nc] == '0') {
                    if (!visited[nr][nc][k]) {
                        visited[nr][nc][k] = true;
                        q.push({nr, nc, k});
                    }
                //벽부수기
                } else if (k < K && !visited[nr][nc][k + 1]) {
                    if (isDay) {
                        visited[nr][nc][k + 1] = true;
                        q.push({nr, nc, (k + 1)});
                    } else {
                        needStay = true;  // 밤이라 못 부숨 -> 한 턴 쉬고 낮에 다시
                    }
                }
            }
            if (needStay) q.push({r, c, k});
        }
        dist++;
    }

    cout << -1 << '\n';
    return 0;
}
