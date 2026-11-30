#include <iostream>
#include <vector>
#include <queue>
using namespace std;

//두마리의 백조
//행 R, 열 C
//물 공간과 접촉한 모든 빙판 공간은 녹음
//대각선은 고려하지 않는다
//몇일이 지나야 백조들이 만날 수 있는지?

//L부터 L까지 이동을 진행해야함
//매번 얼음이 녹는 BFS 탐색, 그리고 갈 수 있는지 탐색하는 방향으로 해도 시간초과가 안날까?
//녹는 최악의 시간 O(N^2), 탐색하는 최악의 시간 O(N^2)
//제한 시간 1초 = 10^8 정도
//R과 C는 1500이하여야 하기 떄문에 1500 * 1500 = 2,250,000
//충분할 것 같은데?

//날짜 수 만큼 반복하기 때문에 225만 * 1000 = 10^9를 넘어가게 됨 시간초과

//최적화 할만한 곳
//매 시간마다 bfs를 안돌아도 될 것 같음 => 그냥 얼음 만나면 다음날 탐색할 큐에 넣어두기?
//보드를 녹일때 전체 보드 탐색이 아닌, 오늘 물이 된 애들만 큐에 넣어두고, 주위에 얼음이 있으면 녹이기

//[처음 시도 버전]
//1. R, C 값 받고 board 생성
//2. 처음부터 백조가 통과할 수 있는지 BFS 진행
//3. 통과 못하면 1초 증가, 얼음 녹이기 함수
//4. 통과 가능하면 return

//[새로운 버전]
//1. R, C 값 받고 board 생성
//2. 입력 때 물 칸 ('.' 와 'L')을 전부 waterQ에 저장
//3. BFS 진행, 백조 만나면 종료, 얼음 만나면 다음날 시작점에 저장
//4. 만나지 못한 나머지 waterQ 주변 얼음 녹이기

vector<vector<char>> board;
//물들이 들어가있는 큐, 추후 "녹을 얼음"이 들어갈 예정
queue<pair<int,int>> waterQ;
//BFS에서 이어서 시작할 큐
queue<pair<int,int>> nextQ;

vector<vector<bool>> visited;

//백조 시작
pair<int,int> sd = {-1, -1};
//백조 끝
pair<int,int> ed = {-1, -1};
int R, C;
int cnt = 0;

//하상좌우
int dr[4] = {1, -1, 0, 0};
int dc[4] = {0, 0, -1, 1};

bool inRange(int r, int c) {
    return (0 <= r && r < R && 0 <= c && c < C);
}

//거위에서부터 거위가 닿는지 보는 BFS
bool BFS() {
    //이어서 하는 큐 불러오기
    queue<pair<int,int>> q;
    swap(q, nextQ);

    while(!q.empty()) {
        pair<int, int> p = q.front();
        q.pop();

        for(int d = 0; d < 4; d++) {
            int nr = p.first + dr[d];
            int nc = p.second + dc[d];

            //범위 밖으로 나갔는지?
            //이미 방문한 곳인지?
            if(!inRange(nr, nc) || visited[nr][nc]) continue;
            //맞닿아 있는 얼음인지?
            if(board[nr][nc] == 'X') {
                //다음에 녹을 얼음이기 때문에 nextQ에 추가
                visited[nr][nc] = true;
                nextQ.push({nr, nc});
                continue;
            }

            //백조의 위치에 닿는지?
            if(nr == ed.first && nc == ed.second) {
                return true;
            }

            //queue에 추가
            q.push({nr, nc});
            visited[nr][nc] = true;
        }
    }

    return false;
}

//보드를 기존보드에서 갱신시키면 전염될 확률이 큼 새로운 보드를 만들어서 진행
void breakIce() {
    queue<pair<int,int>> q;
    swap(q, waterQ);

    while(!q.empty()) {
        pair<int,int> p = q.front();
        q.pop();

        for(int d = 0; d < 4; d++) {
            int nr = p.first + dr[d];
            int nc = p.second + dc[d];

            if(!inRange(nr, nc)) continue;
            //녹일 얼음이 주위에 있다면
            if(board[nr][nc] == 'X') {
                //물로 만들고
                board[nr][nc] = '.';
                //다음에 녹일 water에 넣기
                waterQ.push({nr, nc});
            }
        }
    }
}

int main() {
    cin >> R >> C;
    board.assign(R, vector<char>(C));
    visited.assign(R, vector<bool>(C));

    for(int i = 0; i < R; i++) {
        for(int j = 0; j < C; j++) {
            cin >> board[i][j];
            if(board[i][j] == '.') waterQ.push({i, j});
            if(board[i][j] == 'L') {
                waterQ.push({i, j});

                if (sd.first == -1) {
                    sd = {i, j};
                    nextQ.push({i, j});
                    visited[i][j] = true;
                }
                else ed = {i, j};
            }
        }
    }

    //백조가 서로 닿을때까지
    while(!BFS()) {
        cnt++;
        breakIce();
    }

    cout << cnt << "\n";
}

//[최적화 이전 코드]
//vector<vector<char>> board;
////백조 시작
//pair<int,int> sd = {-1, -1};
////백조 끝
//pair<int,int> ed = {-1, -1};
//int R, C;
//int cnt = 0;
//
////하상좌우
//int dr[4] = {1, -1, 0, 0};
//int dc[4] = {0, 0, -1, 1};
//
//bool inRange(int r, int c) {
//    return (0 <= r && r < R && 0 <= c && c < C);
//}
//
////거위에서부터 거위가 닿는지 보는 BFS
//bool BFS(int r, int c) {
//    vector<vector<bool>> visited;
//    queue<pair<int,int>> q;
//
//    visited.assign(R, vector<bool>(C));
//    q.push({r, c});
//    visited[r][c] = true;
//
//    while(!q.empty()) {
//        pair<int, int> p = q.front();
//        q.pop();
//
//        for(int d = 0; d < 4; d++) {
//            int nr = p.first + dr[d];
//            int nc = p.second + dc[d];
//
//            //범위 밖으로 나갔는지?
//            //이미 방문한 곳인지?
//            if(!inRange(nr, nc) || visited[nr][nc]) continue;
//            //얼음인지?
//            if(board[nr][nc] == 'X') continue;
//
//            //백조의 위치에 닿는지?
//            if(nr == ed.first && nc == ed.second) {
//                return true;
//            }
//
//            //queue에 추가
//            q.push({nr, nc});
//            visited[nr][nc] = true;
//        }
//    }
//
//    return false;
//}
//
////보드를 기존보드에서 갱신시키면 전염될 확률이 큼 새로운 보드를 만들어서 진행
//vector<vector<char>> breakIce() {
//    vector<vector<char>> newBoard = board;
//    for(int i = 0; i < R; i++) {
//        for(int j = 0; j < C; j++) {
//            if(board[i][j] == 'X') {
//                bool breakAble = false;
//                for(int d = 0; d < 4; d++) {
//                    int nr = i + dr[d];
//                    int nc = j + dc[d];
//                    //범위 안에 있고, 물과 닿아있다면
//                    if(inRange(nr, nc) && board[nr][nc] == '.') {
//                        breakAble = true;
//                        break;
//                    }
//                }
//                //맞닿아있으면 새로운 보드에 물, 아니면 얼음
//                if(breakAble) newBoard[i][j] = '.';
//                else newBoard[i][j] = 'X';
//            }
//            //얼음을 제외한 다른것들은 모두 복사
//            else {
//                newBoard[i][j] = board[i][j];
//            }
//        }
//    }
//
//    return newBoard;
//}
//
//int main() {
//    cin >> R >> C;
//    board.assign(R, vector<char>(C));
//    for(int i = 0; i < R; i++) {
//        for(int j = 0; j < C; j++) {
//            cin >> board[i][j];
//            if(board[i][j] == 'L') {
//                if(sd.first == -1) sd = {i, j};
//                else ed = {i, j};
//            }
//        }
//    }
//
//    //백조가 서로 닿을때까지
//    while(!BFS(sd.first, sd.second)) {
//        cnt++;
//        board = breakIce();
//    }
//
//    cout << cnt << "\n";
//}
