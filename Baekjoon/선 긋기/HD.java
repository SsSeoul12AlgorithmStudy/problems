
/*

소요시간 : 약 1시간 23분

선의 총길이 구하기

x, y를 준다 해서 꼭짓점(x, y)으로 생각함. 30분 날리고 시작
-> 질문 게시판에서 문제 이해 참고함.

N번의 x, y에 대해서 x ~ y만큼을 직접 찍기엔 시간초과 날 듯.
x, y의 범위가 너무 큼.

1,000,000번을 -10억에서 10억까지 찍는다면 어우.

선이 겹치거나 붙어있다면, 최소점과 최대점을 갱신하면 됨.

겹치지 않는다면? 그냥 새로 넣으면 됨.
-> 처음에는 겹치지 않는 선을 별도로 관리하려고 했음.
-> 시작점 기준으로 정렬했다면 겹치지 않는 순간
   이전 선의 길이를 확정할 수 있으므로 따로 저장할 필요 없음.

[풀이 방법]

1. 시작점(x) 기준 오름차순 정렬
   1-1. 시작점이 같다면 끝점(y) 기준 내림차순 정렬(끝점은 Math.max()로 갱신하므로 필수 조건은 아님)

2. 첫 번째 선의 시작점과 끝점을 min, max로 초기화

3. 정렬된 배열을 순회하면서 선이 겹치는지 확인
   3-1. 현재 선의 시작점 <= max
        -> 겹치거나 맞닿는 경우
        -> max = Math.max(max, 현재 선의 끝점)
        -> 시작점은 이미 정렬되어 있으므로 min 갱신 불필요

   3-2. 현재 선의 시작점 > max
        -> 겹치지 않는 경우
        -> 기존 선의 길이(max - min)를 result에 합산
        -> 현재 선의 시작점과 끝점으로 min, max 초기화

4. 순회 종료 후 마지막으로 관리하던 선의 길이 합산

시간 복잡도 : O(N log N)
공간 복잡도 : O(N)


*/
class Solution {

    public long solution(int n, int[][] segments) {

        Line[] lines = new Line[n];

        for (int i = 0; i < n; i++) {
            lines[i] = new Line(segments[i][0], segments[i][1]);
        }

        Arrays.sort(lines);

        long result = 0;

        // 첫 번째 선을 기준으로 초기화
        int min = lines[0].x;
        int max = lines[0].y;

        for (int i = 1; i < n; i++) {
            Line line = lines[i];

            if (line.x <= max) {
                // 겹치거나 맞닿는 경우
                max = Math.max(max, line.y);
            } else {
                // 겹치지 않는 경우 기존 선의 길이 합산
                result += (long) max - min;

                // 새로운 선의 시작점과 끝점으로 갱신
                min = line.x;
                max = line.y;
            }
        }

        // 마지막으로 관리하던 선의 길이 합산
        result += (long) max - min;

        return result;
    }

    class Line implements Comparable<Line> {

        int x, y;

        public Line(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public int compareTo(Line other) {
            // 시작점 오름차순
            if (this.x != other.x) return Integer.compare(this.x, other.x);

            // 도착점 내림차순
            return Integer.compare(other.y, this.y);
        }
    }
}
