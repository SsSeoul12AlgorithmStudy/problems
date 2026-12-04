import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        PriorityQueue<Long> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            pq.offer(sc.nextLong());
        }

        for (int i = 0; i < m; i++) {
            long x = pq.poll();
            long y = pq.poll();

            long sum = x + y;

            pq.offer(sum);
            pq.offer(sum);
        }

        long answer = 0;

        while (!pq.isEmpty()) {
            answer += pq.poll();
        }

        System.out.println(answer);
    }
}
