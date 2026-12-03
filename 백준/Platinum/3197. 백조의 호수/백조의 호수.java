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
        
        // str = "10 10\r\n" + //
        //                 ".XXXXXXXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 "XXXXXXLXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 ".XXXXXXXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 "XXXXXXXXXX\r\n" + //
        //                 "LXXXXXXXXX";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0].split(" ")[0]);
        int M = Integer.parseInt(args[0].split(" ")[1]);

        int[][] map = new int[N][M];
        //NM은 1~1500
        //2,250,000 200만.
        int[] backjo = {-1,-1};
        int[] backjojo = {-1,-1};
        for(int i=0; i<N; i++){
            String row = args[i+1]; //split("")은 행마다 String 1500개를 만듦 -> charAt
            for(int j=0; j<M; j++){
                char c = row.charAt(j);
                if(c == '.'){
                    map[i][j] = 0;
                }else if(c == 'X'){
                    map[i][j] = 1;
                }else if(c == 'L'){
                    if(backjo[0]==-1){
                        backjo = new int[]{i,j};
                    }else{
                        backjojo = new int[]{i,j};
                    }
                    map[i][j] = 0;
                }
            }
        }
        //오케이 딱알았다. 

        int[][] meltingMap = new int[N][M];
        for(int i=0; i<N; i++){
            Arrays.fill(meltingMap[i], -1); //-1 = 아직 계산 안 됨. 녹는 날은 최대 2998이라 1500으로는 부족
        }
        int maxDay = melting(map, meltingMap);

        //day일에 만날 수 있으면 day+1일에도 만날 수 있음 -> 날짜를 이분 탐색
        int lo = 0;
        int hi = maxDay;
        while(lo < hi){
            int mid = (lo + hi) / 2;
            if(meeting(backjo, backjojo, meltingMap, mid)){
                hi = mid;
            }else{
                lo = mid + 1;
            }
        }
        System.out.println(lo);
    }
    public static void printMap(int[][] map){
        int N = map.length;
        int M = map[0].length;
        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                System.out.print(map[i][j] +"");
            }
            System.out.print("\n");
        }
    }
    //빙판 계산. 물 칸 전부를 큐에 넣고 BFS 한 번 -> 가장 가까운 물까지의 거리 = 녹는 날
    public static int melting(int[][] map, int[][] meltingMap){
        int N = map.length;
        int M = map[0].length;
        Queue<int[]> q = new ArrayDeque<>(); //LinkedList는 원소마다 노드 객체가 하나 더 붙음

        for(int i=0; i<N; i++){
            for(int j=0; j<M; j++){
                if(map[i][j]==0){ //물(백조 포함)이면 0일에 이미 녹아 있음
                    meltingMap[i][j] = 0;
                    q.offer(new int[]{i,j});
                }
            }
        }

        int maxDay = 0;
        while(!q.isEmpty()){
            int[] cur = q.poll();
            int y = cur[0];
            int x = cur[1];
            for(int d=0; d<4; d++){
                int ny = dy[d] + y;
                int nx = dx[d] + x;
                if(ny<0||nx<0||ny>=N||nx>=M) continue; //장외
                if(meltingMap[ny][nx] != -1) continue; //넣을 때 값을 정해서 중복 삽입 차단
                meltingMap[ny][nx] = meltingMap[y][x] + 1;
                maxDay = Math.max(maxDay, meltingMap[ny][nx]);
                q.offer(new int[]{ny,nx});
            }
        }
        return maxDay;
    }

    static int[] dx = {1,-1,0,0};
    static int[] dy = {0,0,1,-1};
    //day일에 녹아 있는 칸(meltingMap <= day)만 밟아서 만날 수 있는지
    public static boolean meeting(int[] sBackjo, int[] eBackjo, int[][] meltingMap, int day){
        Queue<int[]> q = new ArrayDeque<>();
        int N = meltingMap.length;
        int M = meltingMap[0].length;
        boolean[][] visit = new boolean[N][M];
        q.offer(new int[]{sBackjo[0], sBackjo[1]});
        visit[sBackjo[0]][sBackjo[1]] = true;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            if(cur[0] == eBackjo[0] && cur[1] == eBackjo[1]){
                return true;
            }
            for(int d=0; d<4; d++){
                int ny = dy[d] + cur[0];
                int nx = dx[d] + cur[1];
                if(ny<0||nx<0||ny>=N||nx>=M) continue;
                if(visit[ny][nx]) continue;
                if(meltingMap[ny][nx] > day) continue; //아직 안 녹은 빙판
                visit[ny][nx] = true;
                q.offer(new int[]{ny,nx});
            }
        }
        return false;
    }
}

