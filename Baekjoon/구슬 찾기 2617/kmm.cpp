#include <bits/stdc++.h>
using namespace std;

//N개의 구슬 존재 N은 홀수
//양팔 저울 존재, 한쌍의 구슬을 고르면 어느쪽이 무거운지 알 수 있음
//M개의 쌍을 골라 각각 양팔 저울에 올려 무거운거 구별해냄

//각각의 무겁다의 케이스들을 보고, ** 중간의 구슬이 될 수 없는 구슬들을 구하는것 **

//union find를 하면 될려나..?
//같은 그룹인지만 판별하고, 누가 더 무거운지에 대한 정보는 버리기 때문에 후보군에 올바르지 않음

//연결하다 보면 그래프 형식으로 이어질 것 같은데
// 2 > 1
// 4 > 3
// 5 > 1
// 4 > 2
// 흠 이런 상황에서 중간의 구슬이 될 수 없는건 뭘까
//가벼운거, 무거운거 쪼개고 lesser, greater 를 bfs를 통해 앞뒤가 존재하지 않는지?

//문제 이해를 좀 잘못했었네 끝값이 안되는걸로 이해했는데 정중앙 값이였음
//그럼 그냥 카운트해서 중간값을 넘어가는지로 하면 될 듯

int N, M;

int bfs(vector<vector<int>>& v, vector<bool>& visited, int i) {
    int cnt = 0;
    queue<int> q;
    q.push(i);
    visited[i] = true;

    while(!q.empty()) {
        int val = q.front();
        q.pop();
        
        for(int i = 0; i < v[val].size(); i++) {
            if(visited[v[val][i]]) continue;
            
        	visited[v[val][i]] = true;
        	q.push(v[val][i]);
        	cnt++;
        }
    }

    return cnt;
}

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    
	cin >> N >> M;

  //배열 초기화
  vector<vector<int>> ls(N + 1);
	vector<vector<int>> grt(N + 1);

	for(int i = 0; i < M; i++) {
        int a, b;
        cin >> a >> b;
        //a보다 작은건 b다
        ls[a].push_back(b);
        //b보다 큰 건 a다
        grt[b].push_back(a);
    }

    int ans = 0;

    //중간값
    int half = (N + 1) / 2;

    //모든 배열 탐색 및 bfs 진행
    for(int i = 1; i <= N; i++) {
        vector<bool> visited(N + 1, false);
		    int lessVal = bfs(ls, visited, i);

        fill(visited.begin(), visited.end(), false);
        int greaterVal = bfs(grt, visited, i);

        if(lessVal >= half || greaterVal >= half) ans++;
    }
    
    cout << ans << "\n";
    
    return 0;
}
