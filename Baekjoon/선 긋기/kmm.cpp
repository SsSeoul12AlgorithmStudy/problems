#include <bits/stdc++.h>
using namespace std;

//매우 큰 도화지에 선
//이미 선이 있는 위치에 겹쳐서 그릴 수 있고, 여러번 그은 곳과 차이가 없음

int N;
//시작점이 가장 빠른것부터 정렬이 되게 됨
//만약 다음 배열에서
//첫번째 끝점 > 두번째 시작점 이면 선분이 겹치는거
//겹칠 때 점 2개가 s1, e1 / s2, e2 라고 가정한다면
//s1, max(e1, e2) 가 하나의 선이 됨
priority_queue<pair<long long,long long>, vector<pair<long long, long long>>, greater<>> pq;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    cin >> N;
    for(int i = 0; i < N; i++) {
        long long r, c;
        cin >> r >> c;
        pq.push({r, c});
    }

    long long dist = 0;
    long long curS = pq.top().first, curE = pq.top().second;
    pq.pop();
    
    while(!pq.empty()) {
        long long nxtS = pq.top().first, nxtE = pq.top().second;
        pq.pop();

        //두 선분이 겹칠 때
        if(curE > nxtS) {
            curE = max(curE, nxtE);
        }
        //아닐때
        else {
            dist += (curE - curS);
            curS = nxtS; curE = nxtE;
        }
    }

    dist += (curE - curS);

    cout << dist << "\n";
    return 0;
}
