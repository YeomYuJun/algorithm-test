import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder mainSb = new StringBuilder();
        String str = "";
        String tmp = "";
        ////////////////////////////////////////////
        
        while((tmp=br.readLine()) != null){
            mainSb.append(tmp).append("\r\n");
        } 
        str = mainSb.toString();
            
        ////////////////////////////////////////////
        
        // str = "3 1 3 5\r\n" + //
        //                 "012\r\n" + //
        //                 "201\r\n" + //
        //                 "120";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        String[] line = args[0].split(" ");
    
        int N = Integer.parseInt(line[0]); //교차점 개수
        int S = Integer.parseInt(line[1]); //시작점
        int E = Integer.parseInt(line[2]); //끝점
        int T = Integer.parseInt(line[3]); //늦는 시간, 최대 10억

        int MOD = 1_000_003;

        int cross = 1;
        int[][] map = new int[N][N];


        for(int i=0; i<N;i++){
            map[i] = Arrays.stream(args[i+1].split("")).mapToInt(value -> Integer.parseInt(value)).toArray();
            cross = Math.max(cross,Arrays.stream(args[i+1].split("")).mapToInt(value -> Integer.parseInt(value)).max().getAsInt()); //최대 교차
        }

        //3*2 = 6

        int[][] expandMap = new int[cross*N][cross*N];

        //expandMap[i][j] = i/cross 출발이 j도착의 경우. 

        int NN = cross*N;

        String bitString = Integer.toBinaryString(T);//2진..나눈게 분할케이스?
        for(int i=0; i<N; i++){
            for(int j=1; j<cross; j++){
                expandMap[i*cross + (j-1)][i * cross + j] = 1;
            }
            for (int u = 0; u < N; u++) {
                int w = map[i][u];
                if (w > 0) {
                    expandMap[i * cross + (w - 1)][u * cross] = 1;
                }
            }
        }
        

        int[][] result = divide(T, MOD, expandMap);
        System.out.println(result[(S - 1) * cross][(E - 1) * cross]);
        //[x][a] + [a][b] + [b][c] + [c][d] 
        //[x][x] = 0;

        /**
         * 1~3까지 정확히 5분에 가는 경우의 수 = 8개.
         * 
         * 1 2 = 1
         * 2 3 = 1
         * 3 1 = 1
         * 1 3 = 2 => 5. 경우 1, 즉, 갔던 곳 방문 가능 + 가는 길과 오는 길 길이 다름
         * - n은 2 이상, 10 이하의 정수
         * - A[i][j]는 0 이상, 5 이하의 정수
         * - s와 e는 같을 수 있음
         * - i와 j가 같은 경우 A[i][j]는 0으로 고정
         */
    }
    public static int[][] divide(int T, int MOD, int[][] map){
        if (T < 2) return map;
        int[][] half = divide(T / 2, MOD, map);
        int[][] result = multiply(half, half, MOD);
        if (T % 2 == 1) result = multiply(result, map, MOD);
        return result;
    }
    public static int[][] multiply(int[][] A, int[][] B, int MOD) {
        int n = A.length;
        int[][] C = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                long sum = 0;
                for (int x = 0; x < n; x++) {
                    // i에서 x까지 경우의 수 × x에서 j까지 경우의 수
                    sum += (long) A[i][x] * B[x][j];
                }
                C[i][j] = (int) (sum % MOD);
            }
        }
        return C;
    }

    
}



