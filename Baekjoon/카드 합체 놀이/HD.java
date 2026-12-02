/*

소요시간 : 8분

- 카드에 적힌 숫자는 중복 가능해보임.
- 카드 위치 i가 중요한 듯
- 대신 순서가 중요하기보단 가장 작은 수 2개를 뽑는게 중요해보임

그렇다면 우선순위 큐를 이용해서
m번 2개씩 뽑으면 어떨까.
마지막엔 다 더해버리기.

된다.

+ 범위 계산하기 번거로울거같아서 Long으로 캐스팅해서 사용함

*/
class Solution {
    public long solution(int n, int m, int[] a) {
        long answer = 0;

        PriorityQueue<Long> pq = new PriorityQueue<>();
        for(int a1 : a) {
        	long num = (long) a1;
            pq.offer(num);
		}
        
        // m번동안 2개씩 뽑기
        while(m-- > 0) {
            long n1 = pq.poll();
            long n2 = pq.poll();

            long sum = n1 + n2;

            for(int i = 0; i < 2; i++) pq.offer(sum);
        }

        while(!pq.isEmpty()) {
            answer += pq.poll();
        }
        
        return answer;
    }
}
