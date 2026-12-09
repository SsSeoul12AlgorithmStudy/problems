import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.Queue;
import java.util.ArrayDeque;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int answer = 0;
        int[] degree = new int[n];
        int[] reverseDegree = new int[n];

        ArrayList<Integer>[] nodes = new ArrayList[n];

        for(int i = 0; i < n; i++)
            nodes[i] = new ArrayList<Integer>();

        Queue<Integer> que = new ArrayDeque<Integer>();

        for(int i = 0; i < m; i++){
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken()) - 1;
            int to = Integer.parseInt(st.nextToken()) - 1;

            nodes[from].add(to);
        }

        for(int i = 0; i < n; i++){
            boolean[] visited = new boolean[n];

            que.add(i);
            visited[i] = true;

            while(!que.isEmpty()){
                int node = que.poll();

                for(int next : nodes[node])
                    if(!visited[next]){
                        visited[next] = true;
                        degree[next]++;
                        reverseDegree[i]++;
                        que.add(next);
                    }
            }
        }

        int target = n / 2 + 1;

        for(int i = 0; i < n; i++)
            answer += (degree[i] >= target) || (reverseDegree[i] >= target) ? 1 : 0;

        System.out.print(answer);
    }
}