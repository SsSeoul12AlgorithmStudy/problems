#include <bits/stdc++.h>
using namespace std;

//고려할게 많지 않은듯 많음
//하나하나씩 잘 고려해가면서 적어야할듯
//주석 천천히 달아보고, 예외상황 없는지 생각하면서 ㄱㄱ

//노란색 부분만 pair로 좌표 지정
//int 상태로 배양액 땅 표시 (0은 미선택, 1은 초록, 2는 빨강)
//board는 물, 땅 표시해주는 칸
//redVisited는 빨간 배양액 표시(-1은 미방문, 그 위 숫자들은 몇초에 방문했는지, -2은 꽃)
//greenVisited는 초록 배양액(-1은 미방문, 그 위 숫자들은 몇초에 방문했는지, -2은 꽃)

//전체 행,열
int N, M;
//전체 초록배양액, 빨간배양액
int G, R;

//상하좌우
int dr[4] = {-1, 1, 0, 0};
int dc[4] = {0, 0, -1, 1};

vector<vector<int>> board;
vector<vector<int>> redVisited;
vector<vector<int>> greenVisited;

//배양액들 저장 좌표
vector<pair<int,int>> soil;
//배양액들 상태 저장 (0은 미선택, 1은 초록, 2는 빨강)
vector<int> isSoil;

queue<pair<int,int>> gq;
queue<pair<int,int>> rq;

int cnt = 0;
int ans = 0;

bool inRange(int r, int c) {
    return (0 <= r && r < N && 0 <= c && c < M);
}

void bfs() {
    //한쪽이 끝나도 다른 쪽은 계속 퍼져야 하기 때문에 or로 진행
    while (!gq.empty() || !rq.empty()) {

        //현재 큐에 있는건 1초에 모두 벌어지는 일. 따라서, 현재 큐에 있는걸 모두 소진시키기
        //초록 먼저 1초 진행
        int gsz = gq.size();
        while (gsz--) {
            pair<int,int> gp = gq.front();
            gq.pop();

            //큐에 들어간 뒤 꽃이 되었으면 더 이상 퍼지지 않음
            if (greenVisited[gp.first][gp.second] == -2) continue;

            for (int d = 0; d < 4; d++) {
                int gnr = gp.first + dr[d];
                int gnc = gp.second + dc[d];

                if (!inRange(gnr, gnc)) continue;
                if (board[gnr][gnc] == 0) continue;
                //초록이 이미 방문 or 빨강이 이미 방문한 칸은 못 감
                if (greenVisited[gnr][gnc] != -1 || redVisited[gnr][gnc] != -1) continue;

                greenVisited[gnr][gnc] = greenVisited[gp.first][gp.second] + 1;
                gq.push({gnr, gnc});
            }
        }

        //빨강도 1초 진행
        int rsz = rq.size();
        while (rsz--) {
            pair<int,int> rp = rq.front();
            rq.pop();

            for (int d = 0; d < 4; d++) {
                int rnr = rp.first + dr[d];
                int rnc = rp.second + dc[d];

                if (!inRange(rnr, rnc)) continue;
                if (board[rnr][rnc] == 0) continue;
                //이미 빨강 or 꽃 (초록 같이 검사 안하는 이유는 꽃이 될 가능성이 있기 때문)
                if (redVisited[rnr][rnc] != -1) continue;

                int nxt = redVisited[rp.first][rp.second] + 1;

                //같은 시간에 초록이 도착 -> 꽃으로 변경
                if (greenVisited[rnr][rnc] == nxt) {
                    greenVisited[rnr][rnc] = -2;
                    redVisited[rnr][rnc] = -2;
                    cnt++;
                }
                //초록이 더 먼저 방문한 칸이면 빨강은 못 감
                else if (greenVisited[rnr][rnc] != -1) {
                    continue;
                }
                else {
                    redVisited[rnr][rnc] = nxt;
                    rq.push({rnr, rnc});
                }
            }
        }
    }
}

//depth 대신 초록 빨강 g, r 개수로 관리
void comb(int g, int r, int start) {
    //배양액을 모두 넣었을 때
    if (g == 0 && r == 0) {
        cnt = 0;
        gq = queue<pair<int,int>>();
        rq = queue<pair<int,int>>();

        //방문 배열 매번 초기화
        greenVisited.assign(N, vector<int>(M, -1));
		redVisited.assign(N, vector<int>(M, -1));

        //큐에 모두 넣고, 시작 칸은 0초로 표시
        for (int i = 0; i < (int)soil.size(); i++) {
            if (isSoil[i] == 1) {
                greenVisited[soil[i].first][soil[i].second] = 0;
                gq.push(soil[i]);
            }
            else if (isSoil[i] == 2) {
                redVisited[soil[i].first][soil[i].second] = 0;
                rq.push(soil[i]);
            }
        }

        //bfs
        bfs();
        ans = max(ans, cnt);
        return;
    }

    //0으로 선택하지 않을지, 1로 초록배양액을 넣고 g 차감 / 2로 빨강배양액 넣고 r 차감
    for (int i = start; i < soil.size(); i++) {
        if (g > 0) {
            isSoil[i] = 1;
            comb(g - 1, r, i + 1);
        }
        if (r > 0) {
            isSoil[i] = 2;
            comb(g, r - 1, i + 1);
        }
        isSoil[i] = 0;
    }
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    cin >> N >> M >> G >> R;
    board.assign(N, vector<int>(M, -1));
    redVisited.assign(N, vector<int>(M, -1));
    greenVisited.assign(N, vector<int>(M, -1));

    for (int i = 0; i < N; i++) {
        for (int j = 0; j < M; j++) {
            cin >> board[i][j];
            if (board[i][j] == 2) {
                soil.push_back({i, j});
            }
        }
    }
    isSoil.assign(soil.size(), 0);

    comb(G, R, 0);
    cout << ans << "\n";
    return 0;
}
