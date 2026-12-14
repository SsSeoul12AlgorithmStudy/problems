import java.io.*;
import java.util.*;

public class Main {
    /*
    26/12/14 11:27 ~

    C개의 공유기를 N개의 집에 배치할 때
    가장 가까운 공유기 사이의 거리의 최댓값을 구하는 함수를 작성해야 한다

	직관적으로 생각할 때 첫번째 집을 건너뛰는 것보다는 첫번째 집에 공유기를 설치하는 것이
    가장 가까운 거리를 최대화할 수 있어보인다

    두 공유기 사이의 최소 거리를 x라고 할 때, x의 구간에 대해 이분 탐색을 할 수 있어보인다
	- x가 증가함에 따라서 배치가능 -> 배치불가능으로 바뀌는 단조성을 보이므로

    답은 배치 가능의 마지막 값을 구하면 된다
    */

    static int N, C;
    static int[] houses;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 입력
        String line = br.readLine();
        String[] token = line.split(" ");

        N = Integer.parseInt(token[0]);
        C = Integer.parseInt(token[1]);

        houses = new int[N];
        for(int i = 0; i < N; i++){
            houses[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(houses);

        // System.out.println(Arrays.toString(houses));

        // 이분탐색으로 최대거리 계산
        int lo = 0;
        int hi = 1000_000_001;
        while(lo + 1 < hi){
            int mid = (lo + hi) / 2;

            if(possible(mid)){
                lo = mid;
            }
            else{
                hi = mid;
            }
        }

        // 정답 출력
        System.out.println(lo);

    }

    static boolean possible(int minDist){
        // C개의 공유기를 세울 수 있는지 확인
        int accessPoints = 1;

        int cur = 0;
        for(int next = 1; next < N; next++){
            if(houses[next] - houses[cur] >= minDist){
                accessPoints++;
                cur = next;
            }
        }

        // System.out.printf("minDist=%d aps=%d \n", minDist, accessPoints);

        return accessPoints >= C;
    }
}