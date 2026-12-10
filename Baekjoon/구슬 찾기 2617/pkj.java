// dfs

import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static ArrayList<Integer>[][] relation; // 구슬 번호에 따라 해당 구슬보다 가벼운 구슬은 0행에 무거운 구슬은 1행에

    public static void main(String[] args) throws IOException {
        input();
        int answer = findBead();
        
        System.out.println(answer);
    }

  // 구슬 쌍 입력받기
    static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        relation = new ArrayList[2][n + 1];

        for (int i = 1; i <= n; i++) {
            relation[0][i] = new ArrayList<>();
            relation[1][i] = new ArrayList<>();
        }

      // 구슬의 관계성 저장
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int heavy = Integer.parseInt(st.nextToken());
            int light = Integer.parseInt(st.nextToken());

            relation[0][heavy].add(light);
            relation[1][light].add(heavy);
        }
    }

    //가운데에 못오는 구슬 찾기
    static int findBead() {
        int answer = 0;
        int mid = (n + 1) / 2;

        for (int i = 1; i <= n; i++) {
            boolean[] leftVisited = new boolean[n + 1];
            boolean[] rightVisited = new boolean[n + 1];
            leftVisited[i] = true;
            rightVisited[i] = true;

            // 나보다 가벼운 구슬 찾기
            int leftCnt = findLeft(0, leftVisited, i);
            // 나보다 무거운 구슬 찾기
            int rightCnt = findRight(0, rightVisited, i);

            // 만약 가볍거나 무거운 구슬이 mid과 같거나 크다면 나는 중간에 못옴
            if (leftCnt >= mid || rightCnt >= mid) answer++;
        }

        return answer;
    }

    // 가벼운 구슬들 다 찾기
    static int findLeft(int cnt, boolean[] visited, int point) {
        for (int next : relation[0][point]) {
            if (!visited[next]) {
                visited[next] = true;
                cnt++;
                cnt = findLeft(cnt, visited, next);
            }
        }

        return cnt;
    }

    // 무거운 구슬들 다 찾기
    static int findRight(int cnt, boolean[] visited, int point) {
        for (int next : relation[1][point]) {
            if (!visited[next]) {
                visited[next] = true;
                cnt++;
                cnt = findRight(cnt, visited, next);
            }
        }

        return cnt;
    }
}
