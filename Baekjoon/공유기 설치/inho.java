import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N, C;
    static int[] houses;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        N = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        houses = new int[N];
        for(int i = 0; i < N; i++)
            houses[i] = Integer.parseInt(br.readLine());
        Arrays.sort(houses);

        int result = 1;
        int bottom = 1;
        int top = (houses[N - 1] - houses[0]) / (C - 1);
        int mid;
        while(bottom <= top){
            mid = (top + bottom) / 2;
            if(calc(0, mid, C - 1)){
                result = mid;
                bottom = mid + 1;
            }else
                top = mid - 1;
            
        }
        System.out.println(result);
        
    }

    public static boolean calc(int startIndex, int targetNum, int remainCut){
        if(remainCut <= 1)
            return houses[N - 1] - houses[startIndex] >= targetNum;

        if(N - startIndex < remainCut)
            return false;
        
        else
            for(int i = startIndex + 1; i < N; i++)
                if(houses[i] - houses[startIndex] >= targetNum)
                    return calc(i, targetNum, remainCut - 1);
        return false;
    }
}

/*
    1부터 (Xn - X1) / (c - 1) 까지 이진 탐색?
    Xn - X1 의 최대값 1,000,000,000
    C의 최대값 200,000

    N이 200,000 이라고 가정.
    이진 탐색 범위 : 최대 1,000,000,000 = 2^30 -> 20만 번 * 30번.
                    최소         5,000 = 2^12 -> 20만 번 * 12번.
                    
                    
5 3
1
2
8
4
9

0 1 2 3 4
1 2 4 8 9


*/