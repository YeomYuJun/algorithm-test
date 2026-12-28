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
        
        // str = "5\r\n" + //
        //                 "1 1 0 1 1\r\n" + //
        //                 "0 1 0 0 0\r\n" + //
        //                 "1 0 1 0 1\r\n" + //
        //                 "1 0 0 0 0\r\n" + //
        //                 "1 0 1 1 1";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    static int SN = 0;
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]);
        SN = N;
        //1 = 놓을 수 있는 곳. 
        //0 놓을 수 없는 곳. 
        //N = 1~9
        int[][] map = new int[N][N];
        boolean[][] bMap  = new boolean[N][N];
        for(int i=0; i<N; i++){
            String[] row = args[i+1].split(" ");
            for(int j=0; j<N; j++){
                int cur = Integer.parseInt(row[j]);
                map[i][j] = cur;
                bMap[i][j] = cur==1; 
            }
        }

        //흰 칸((y+x)%2==0)과 검은 칸((y+x)%2==1)의 비숍은 서로의 대각선에 올 수 없으므로 따로 구해서 더함
        //cur = {y, x, 놓은 개수}. x=-1 에서 시작해야지 dfs 가 00부터 봄
        boolean[][] bishop = new boolean[N][N];
        MAX = 0;
        int[] cur = {0, -1, 0};
        dfs(map, bishop, cur, 0);
        int white = MAX;

        bishop = new boolean[N][N];
        MAX = 0;
        cur = new int[]{0, -1, 0};
        dfs(map, bishop, cur, 1);
        int black = MAX;

        System.out.println(white + black);

    }
    static int MAX = 0;
    public static void dfs(int[][] map, boolean[][] bishop, int[] cur, int color){
        int y = cur[0];
        int x = cur[1];
        MAX = Math.max(MAX,cur[2]);
        for(int i=y; i<SN; i++){
            int nx = i==y ? x+1 : 0;
            for(int j=nx; j<SN; j++){
                if((i+j)%2 != color) continue;
                if(map[i][j]==0) continue;

                int[] nex = {i,j, cur[2]+1};
                if(check(bishop, nex)){
                    bishop[i][j] = true;
                    dfs(map,bishop,nex,color);
                    bishop[i][j] = false;
                }
            }
        }

    }
    public static void printBishop(boolean[][] bishop){
        System.out.println("┌─┬─┬─┬─┬─┐");
        for(int i=0; i<SN; i++){
            System.out.print("│");
            for(int j=0; j<SN; j++){
                System.out.print(bishop[i][j] ? "B" : " ");
                System.out.print("│");
            }  
            System.out.println();
            if(i<SN-1){
                System.out.println("├─┼─┼─┼─┼─┤");
            }
        }
        System.out.println("└─┴─┴─┴─┴─┘");
    }
    public static boolean check(boolean[][] bishop, int[] cur){
        int y = cur[0];
        int x = cur[1];

        //지나온 곳만 보면 됨 우하좌하 볼 필요 없음
        //좌상
        int ny = y-1;
        int nx = x-1;
        while(ny>=0 && nx>=0){
            if(bishop[ny--][nx--]) return false;
        }
        //우상
        ny = y-1; nx = x+1;
        while(ny>=0 && nx<SN){
            if(bishop[ny--][nx++]) return false;
        }
        return true;
    }

    
}