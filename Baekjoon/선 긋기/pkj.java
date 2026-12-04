import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[][] lines;

    public static void main(String[] args) throws IOException {
        input();
        sortLines();
        int answer = calLen();

        System.out.println(answer);
    }

    static void input() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        lines = new int[n][2];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            lines[i][0] = Integer.parseInt(st.nextToken());
            lines[i][1] = Integer.parseInt(st.nextToken());
        }
    }

    static void sortLines() {
        Arrays.sort(lines, (a, b) -> Integer.compare(a[0], b[0]));
    }

    static int calLen() {
        int start = lines[0][0];
        int end = lines[0][1];
        int total = 0;

        for (int i = 1; i < n; i++) {
            int nextStart = lines[i][0];
            int nextEnd = lines[i][1];

            if (nextStart <= end) {
                end = Math.max(end, nextEnd);
            } 
            else {
                total += (end - start);
                start = nextStart;
                end = nextEnd;
            }
        }

        total += (end - start);

        return total;
    }
}
