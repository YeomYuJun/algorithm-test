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
        
        // str = "3 7\r\n" + //
        //                 "3942178\r\n" + //
        //                 "1234567\r\n" + //
        //                 "9123532";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0].split(" ")[0]);
        int M = Integer.parseInt(args[0].split(" ")[1]);

        int[][] map = new int[N][M];
        for(int i=0; i<N; i++){
            String[] row =args[i+1].split("");
            for(int j=0; j<M; j++){
                if(row[j].equals("H")) continue;
                map[i][j] = Integer.parseInt(row[j]);
            }
        }
        onPath = new boolean[N][M];
        int[][] visitCount = new int[N][M];
        for(int i=0; i<N; i++){
            Arrays.fill(visitCount[i], -1);
        }
        play(map, new int[]{0,0,0}, visitCount);
        System.out.println(MAX);
    }
    static boolean[][] onPath;

    static Integer MAX = -999;
    public static void play(int[][] map, int[] cur, int[][] visitCount){
        int curY = cur[0];
        int curX = cur[1];
        int curC = cur[2];
        if(curX <0 || curY<0 || curX>=map[0].length || curY >= map.length || map[cur[0]][cur[1]]==0){
            MAX = Math.max(curC, MAX);
            return;
        }
        if (onPath[curY][curX]) {  
            MAX = -1;
            return;
        }

        int[] dx = {1,-1,0,0};//동 서 X X
        int[] dy = {0,0,1,-1};//X X 남 북
        
        int dist = map[curY][curX]; //가야할 거리
        if(visitCount[curY][curX] >= curC) return;
        visitCount[curY][curX] = curC;
        onPath[curY][curX] = true;
        for(int i=0; i<4; i++){
            int nx = dx[i] * dist;
            int ny = dy[i] * dist;
            play(map, new int[]{ny+curY,nx+curX, curC+1}, visitCount);
            if (MAX == -1) return;
        }
        onPath[curY][curX] = false;
    }
}




//닫힌 루프가 될 수 있음 4 > 3 > 1 > 2 > 1 > 2 > 1 > 2...
//나를 방문한 좌표가 또 온다? 무한루프
//[x,y]에서 [x2,y2]로 갔다.

