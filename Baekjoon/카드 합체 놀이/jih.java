import java.io.*;
import java.util.*;

public class Main {
    /*
    26/12/4 9:26 ~ 

    카드합체를 m번 수행할 후에 카드에 적힌 수의 합의 최솟값을 구하는 함수를 작성

    매턴마다 n개의 카드 더미에서 가장 작은 2개를 합쳐야한다
    -> 우선순위큐
    */
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();
        
        String[] token = line.split(" ");
        int N = Integer.parseInt(token[0]);
        int M = Integer.parseInt(token[1]);

        PriorityQueue<Long> cards = new PriorityQueue<>();

        line = br.readLine();
        token = line.split(" ");
        for(int i = 0; i < N; i++){
        	cards.offer(Long.parseLong(token[i]));
        }

        // System.out.println(cards);

        for(int turn = 0; turn < M; turn++){
            long a = cards.poll();
            long b = cards.poll();

            cards.offer(a + b);
            cards.offer(a + b);
        }

        long answer = 0;
        
        while(!cards.isEmpty()){
            answer += cards.poll();
        }

        System.out.println(answer);
    }
}