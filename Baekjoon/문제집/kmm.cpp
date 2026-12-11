#include <bits/stdc++.h>
using namespace std;

//N개의 문제는 모두 풀어야함
//먼저 푸는 것이 좋은 문제가 있는 문제는, 반드시 먼저 풀어야함
//가능하면 쉬운 문제부터

//4 > 2
//3 > 1
//쉬운 문제부터 풀기 때문에 3 1 4 2

//일단 처음에는 pq에 집어넣는게 좋을 것 같은데

//그 뒤에 조건으로 정해진 애들은 어떻게 정하지 흠
//조건이 정해진 애들은 특정 숫자보다 더 늦게 나와야함
//그럼 앞에 가중치를 넣어두고 pq를 하는게 맞나? (ex. {0, 1})
//근데 그럼 반례가 생김 3 1 4 2 는 지금 가중치가 (0, 1, 0, 1)이 된거잖아
//그럼 특정 숫자가 나오면 가중치가 줄어들게 하면 어떨까
//그럼 매핑을 해둬? ex) 3을 쓰면 별도 vector에서 v[3] = {1} 이 있어서 1 감소
//오 좋은데
//그러면 가중치가 0이 되면 pq에다가 넣는 방식으로 하면 되겠네
//pq는 그럼 가중치 필요없음 값만 넣는걸로

int N, M;
//매핑해두는 idx
vector<vector<int>> idx;
//가중치 기록
vector<int> weight;
//숫자만 넣기
priority_queue<int, vector<int>, greater<>> pq;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

	cin >> N >> M;
    idx.resize(N + 1);
    weight.assign(N + 1, 0);

  //4 > 2
	//3 > 1
	//쉬운 문제부터 풀기 때문에 3 1 4 2
    for(int i = 0; i < M; i++) {
        int a,b; cin >> a >> b;
        //a를 사용하게 되면 b에 대한 가중치를 1 감소
        idx[a].push_back(b);
        //가중치 증가 (클수록 후순위)
    	weight[b]++;
    }

	for(int i = 1; i <= N; i++) 
        if(weight[i] == 0) pq.push(i);
    
	while(!pq.empty()) {
        int val = pq.top(); pq.pop();
        cout << val << " ";

        //연결되어 있는 가중치들 감소
        for(int t : idx[val]) {
            --weight[t];
            if(weight[t] == 0) pq.push(t);
        }
    }
    
    return 0;
}
