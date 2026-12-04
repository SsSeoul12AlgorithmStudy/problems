import java.io.*;
import java.util.*;

public class Main {
    /*
    26/12/4 21:26 ~ 22:26

    수직선에서 그은 선들이 이루는 길이의 합을 구하자

	대충 이런 느낌인데
	- 구간에 집합에 추가한다
    - 구간이 겹치면 하나의 구간으로 합친다
    - 집합에 있는 구간의 길이의 합을 구한다

    선의 개수 N <= 100만

    N log N 정도의 시간복잡도로 구현해야 한다

    선들을 이루는 좌표의 개수 = 2*N <= 200만 

    이 좌표를 선형탐색하면서 길이를 잴 수 있을 것 같다
    - 시작점을 처음 만나면 끝점을 찾아서 이동
    - 끝점을 만나기 전에 시작점을 만나면 무시
    - 끝점을 만나면 길이를 누적
    - 끝점을 만난 이후에 시작점을 만나면 길이 0으로 초기화
    */

    static class Point{
        int value;
        boolean isStart;

        public Point(int value, boolean isStart){
            this.value = value;
            this.isStart = isStart;
        }
    }
   
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        List<Point> pos = new ArrayList<>();
        
        for(int i = 0; i < N; i++){
			String line = br.readLine();

            String[] token = line.split(" ");
            
			int s = Integer.parseInt(token[0]);
            int e = Integer.parseInt(token[1]);
            
            pos.add(new Point(s, true));
            pos.add(new Point(e, false));
        }

        pos.sort((a, b) -> a.value - b.value);
        // System.out.println(pos);
        
        int sum = 0;
        int startCount = 0;
        int lineStart = 0;
        
        for(int i = 0; i < pos.size(); i++){
            Point cur = pos.get(i);
            if(!cur.isStart){
                startCount -= 1;
                if(startCount == 0){
                    sum += cur.value - lineStart;
                	// System.out.printf("sum %d start %d end %d\n", sum, lineStart, pos.get(i));
                }
            }
            if(cur.isStart){
                if(startCount == 0) lineStart = cur.value;
                startCount += 1;
            }
        }

        System.out.println(sum);
    }
}
