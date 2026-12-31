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

        // str = "10\r\n" + //
        //                 "1 1 1\r\n" + //
        //                 "10 5 1\r\n" + //
        //                 "1 1 1\r\n" + //
        //                 "2 8 2\r\n" + //
        //                 "16 3 1\r\n" + //
        //                 "12 5 1\r\n" + //
        //                 "13 3 2\r\n" + //
        //                 "19 16 3\r\n" + //
        //                 "12 19 5\r\n" + //
        //                 "8 20 1";

        ////////////////////////////////////////////

        String[] list = str.split("\r\n");
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]);


        int[][] quest = new int[N][3]; // N=50

        int maxStat = 0;
        for(int i=0; i<N; i++){
            String[] row = args[i+1].split(" ");

            int qSTR = Integer.parseInt(row[0]);
            int qINT = Integer.parseInt(row[1]);
            int qPNT = Integer.parseInt(row[2]);
            maxStat = Math.max(Math.max(qSTR,qINT),maxStat);

            quest[i] = new int[]{qSTR, qINT, qPNT};
        }

        // stat[힘][지력] = 도달 가능한 스탯?
        boolean[][] stat = new boolean[maxStat+1][maxStat+1];
        Queue<int[]> queue = new ArrayDeque<>();
        stat[1][1] = true;
        queue.add(new int[]{1, 1});

        int answer = 0;
        while(!queue.isEmpty()){
            int[] cur = queue.poll();
            int STR = cur[0];
            int INT = cur[1];

            // 스탯은 줄지 않으므로 이전에 깬 퀘스트도 이 조건에 전부 포함
            int clear = 0;
            int REMAIN = -(STR-1) - (INT-1); // 이미 투자한 포인트
            for(int[] q : quest){
                if(q[0] <= STR || q[1] <= INT){
                    clear++;
                    REMAIN += q[2];
                }
            }
            answer = Math.max(answer, clear);

            if(REMAIN <= 0) continue;

            // maxStat 에 도달하면 모든 퀘스트를 깨므로 그 이상은 올리지 않음
            if(STR < maxStat && !stat[STR+1][INT]){
                stat[STR+1][INT] = true;
                queue.add(new int[]{STR+1, INT});
            }
            if(INT < maxStat && !stat[STR][INT+1]){
                stat[STR][INT+1] = true;
                queue.add(new int[]{STR, INT+1});
            }
        }

        System.out.println(answer);
    }

}
