/*

### 첫 번째 접근

가장 먼저 든 생각은, 이 문제는 BFS로 풀 수 있지만 다른 BFS와 약간 다르다는 것이다.

일단 얼음이 며칠 째에 녹는지를 구하는 BFS는 일반적인 BFS와 비슷할 것이라 생각했다. 시작점을 물칸으로 두고, 물칸에서 전파하면서 거리를 구하면 된다.

백조가 만날 수 있냐의 경우는 날짜가 지날 때마다 새로 BFS를 해서 구해야 되나? 생각이 들었다.

그런데 그렇게 하게 되면, BFS를 여러 번 반복해서 해야 하기 때문에 무조건 시간초과가 날 것이라고 생각했다. 따라서 한 번의 BFS로 끊기지 않고 진행하는 방법을 생각했다..

### 두 번째 접근

이전에 풀었던 대문자 문 - 소문자 열쇠 문제에서 아이디어를 얻었다. 다음 칸이 X일 때 만약 해당 칸이 녹는 날짜가 현재 날짜보다 이후라면 막혔다고 생각하고, 녹는 날짜 인덱스의 큐에 푸쉬한다.

그리고 이후 날짜가 지난 후 다음 반복문을 진행하기 전에 오늘 녹는 큐의 값들을 지금 큐에 푸쉬해준다. 그렇게 오늘의 반복문을 진행한다.

개인적으로 반복문의 순서 구상이 중요했던 문제인 것 같다.

1. 각 얼음이 언제 녹는지 BFS를 진행해서 녹는 날짜 구하기
2. 무한 반복문
    1. 오늘 녹은 애들 백조 BFS 큐에 넣기 (처음이라면 백조 시작점 넣기)
    2. 현재 큐가 비워질 때까지 백조 BFS 진행
        
        ⇒ 여기서 만약 얼음에 막혔는데 아직 안 녹았다면 ICED[녹는 날짜] 큐에 넣고 vis = 1로 재방문하지 않도록 해주기.
        
    3. 마지막에 day++

### 키 아이디어

막혔을 때 다른 큐에 넣었다가 막히지 않을 때 다시 본래 큐에 넣어주는 발상이 좋았던 것 같다.

  */

#include <bits/stdc++.h>
using namespace std;

const int MX = 1500;
string board[MX];
int vis[MX][MX];
int when_melt[MX][MX];
pair<int,int> dir[4] = {{0,1}, {0,-1}, {1,0}, {-1,0}};

void Melt(int R, int C) {
    queue<pair<int,int>> Q;

    for (int i = 0; i < R; i++) {
        for (int j = 0; j < C; j++) {
            when_melt[i][j] = -1;
            if (board[i][j] == '.' || board[i][j] == 'L') {
                Q.push({i,j});
                when_melt[i][j] = 0;
            }
        }
    }

    while(!Q.empty()) {
        pair<int,int> cur = Q.front();  Q.pop();
        for (pair<int,int> d : dir) {
            int dx = d.first + cur.first;
            int dy = d.second + cur.second;
            if (dx < 0 || dy < 0 || dx >= R || dy >= C) continue;
            if (when_melt[dx][dy] >= 0 || board[dx][dy] == 'L') continue;
            when_melt[dx][dy] = when_melt[cur.first][cur.second] + 1;
            Q.push({dx,dy});
        }
    }
}

int main() {
    int R, C;
    cin >> R >> C;

    queue<pair<int,int>> ICED[MX];
    queue<pair<int,int>> Q;

    bool once = true;
    for (int i = 0; i < R; i++) {
        cin >> board[i];
        if (once) {
            for (int j = 0; j < C; j++) {
                if (board[i][j] == 'L') {
                    Q.push({i,j});

                    vis[i][j] = 1;
                    once = false;
                    break;
                }
            }
        }
    }
    
    Melt(R, C);

    int day = 0;
    while (true) {
        if (day > 0) {
            while(!ICED[day].empty()) {
                pair<int,int> cur = ICED[day].front();  ICED[day].pop();
                Q.push({cur.first, cur.second});
            }
        }
        while(!Q.empty()) {
            pair<int,int> cur = Q.front();  Q.pop();
            if (board[cur.first][cur.second] == 'L') {
                if (!once)  once = true;
                else {
                    cout << day << '\n';
                    return 0;
                }
            }
            for (pair<int,int> d : dir) {
                int dx = d.first + cur.first;
                int dy = d.second + cur.second;
                if (dx < 0 || dy < 0 || dx >= R || dy >= C) continue;
                if (vis[dx][dy])    continue;
                if (board[dx][dy] == 'X' && when_melt[dx][dy] > day) {
                    ICED[when_melt[dx][dy]].push({dx,dy});
                    vis[dx][dy] = 1;
                    continue;
                } 
                Q.push({dx,dy});
                vis[dx][dy] = 1;
                
            }
        }
        day++;
    }

}
