import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.ArrayDeque;

public class Main {

    static int N, M;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        boolean[] printed = new boolean[N];
        int[] priorCnt = new int[N];
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        Queue<Integer>[] tails = new ArrayDeque[N];

        for(int i = 0; i < M; i++){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken()) - 1;
            int b = Integer.parseInt(st.nextToken()) - 1;
            priorCnt[b] ++;
            if(tails[a] == null)
                tails[a] = new ArrayDeque<Integer>();
            tails[a].add(b);
        }

        pq.add(0);
        int processed = 1;
        while(pq.peek() < N){
            int current = pq.poll();
            if(printed[current]) continue;
            pq.add(processed ++);
            if(priorCnt[current] > 0)
                continue;
            
            while(tails[current] != null && !tails[current].isEmpty()){
                int next = tails[current].poll();
                pq.add(next);
                priorCnt[next]--;
            }
            sb.append(current + 1).append(" ");
            printed[current] = true;
        }
        System.out.println(sb.toString());
    }
}