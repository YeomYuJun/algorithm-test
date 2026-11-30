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
        
        // str = "1\r\n" + //
        //                 "5 3 6\r\n" + //
        //                 "0 2\r\n" + //
        //                 "1 2\r\n" + //
        //                 "2 2\r\n" + //
        //                 "3 2\r\n" + //
        //                 "4 2\r\n" + //
        //                 "4 0";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int T = Integer.parseInt(args[0]);
        int idx = 1;
        for(int i=0; i<T; i++){
            String[] row = args[idx++].split(" ");
            
            int N = Integer.parseInt(row[0]);
            int M = Integer.parseInt(row[1]);
            int K = Integer.parseInt(row[2]);

            int[][] map = new int[N][M];
            for(int k=0; k<K; k++){
                String[] xy = args[idx++].split(" ");
                int y = Integer.parseInt(xy[0]);
                int x = Integer.parseInt(xy[1]);
                map[y][x] = 1;
            }

            boolean[][] visit = new boolean[N][M];

            //bfs
            int zilung2 = 0;
            for(int p=0; p<N; p++){
                for(int q=0; q<M; q++){
                    if(map[p][q]==0) continue;
                    if(visit[p][q]) continue;

                    zilung2++;
                    //BFS 시작
                    int[] pos = new int[]{p,q};
                    Queue<int[]> que = new LinkedList<>();        
                    que.add(pos);
                    while(!que.isEmpty()){
                        int[] cur = que.poll();
                            
                        for(int d=0; d<4; d++){
                            int ny = dy[d] + cur[0];
                            int nx = dx[d] + cur[1];
                            if(ny<0 || nx <0 || ny>=N || nx>= M) continue; //장외
                            if(visit[ny][nx]) continue; //방문함
                            if(map[ny][nx] == 0) continue;  // 뱌추없음
                            visit[ny][nx]=true;
                            que.add(new int[]{ny,nx});
                        }
                    }
                }
            }
            System.out.println(zilung2);
        }
    }
    static int[] dx = {1,0,-1,0};
    static int[] dy = {0,1,0,-1};  // 동 남 서 북
}

