#include <bits/stdc++.h>
using namespace std;

//자연수가 쓰여진 카드 n장
//i번 카드엔 a(i)가 쓰여있음

//x번 카드, y번 카드 골라 두 장에 쓰여진 수를 더한값 계산
//계산한 값 x번 카드, y번 카드 두 장 모두에 덮어 씀

//m번 진행
//n장의 카드에 쓰여있는 수를 모두 더한값이 이 놀이의 점수가 됨

//가장 작은 점수를 계산

//m번 합치는 거라면, 그냥 pq로 가장 작은 숫자들을 계속 더하면서 뒤로 m번 진행
//그 후 총합 구하기

long long N, M;
priority_queue<long long, vector<long long>, greater<>> pq;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

	cin >> N >> M;
    for(int i = 0; i < N; i++) {
        long long t; cin >> t;
        pq.push(t);
    }

	for(int i = 0; i < M; i++) {
        long long a = pq.top();
        pq.pop();
        long long b = pq.top();
        pq.pop();

        long long nxt = a + b;
        pq.push(nxt); pq.push(nxt);
    }

    long long ttl = 0;
    while(!pq.empty()) {
        long long t = pq.top();
        pq.pop();
        ttl += t;
    }

    cout << ttl << "\n";
    
    return 0;
}
