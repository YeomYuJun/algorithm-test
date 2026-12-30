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
        
        // str = "4\r\n" + //
        //                 "AB BA CA BC CB AC";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    static Deque<Integer> A = new ArrayDeque<>();
    static Deque<Integer> B = new ArrayDeque<>();
    static Deque<Integer> C = new ArrayDeque<>();

    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]);
        if(N==1) {
            System.out.println(1);
            return;
        }


        String[] row = args[1].split(" ");
        char[][] method = new char[6][2];
        for(int i=0; i<6; i++){
            method[i][0] = row[i].charAt(0);
            method[i][1] = row[i].charAt(1);
        }

        //하노이 탑은 최대 3개, 초기 상태
        for(int i=1; i<=N; i++){
            A.add(i);
        }
        //------------------------------

        int cur = 0;
        int mv = 0;

        long[] Sn = new long[31];
        Sn[1] = 1;
    
        while(!(B.size() == 2 || C.size() == 2)){ //둘 중 하나가 2까지.
            for(int i=0; i<6; i++){ //0~5까지
                //1. 시작지점이 cur과 같은가,
                int curS = getStack(method[i][0]);
                if(curS == 31) continue;
                int curE = getStack(method[i][1]);
                if(curS == cur) continue;
                
                if(curS < curE){ //도착지보다 작은 경우에만 0->1로 옮길 수 있음
                    //옮길 수 있음. 
                    cur = curS;
                    minus(method[i][0]);
                    plus(method[i][1], curS);
                    break;
                }
            }
            mv++;
        }
        Sn[2] = mv;
        if(N==2){
            System.out.println(Sn[2]);
            return;
        }
        while(!(B.size() == 3 || C.size() == 3)){ //둘 중 하나가 3까지.
            for(int i=0; i<6; i++){ //0~5까지
                //1. 시작지점이 cur과 같은가,
                int curS = getStack(method[i][0]);
                if(curS == 31) continue;
                int curE = getStack(method[i][1]);
                if(curS == cur) continue;
                
                if(curS < curE){ //도착지보다 작은 경우에만 0->1로 옮길 수 있음
                    //옮길 수 있음. 
                    cur = curS;
                    minus(method[i][0]);
                    plus(method[i][1], curS);
                    break;
                }
            }
            mv++;
        }
        
        Sn[3] = mv;
        long a = (Sn[3] - Sn[2]) / (Sn[2] - Sn[1]);
        long b = Sn[2] - a * Sn[1];
        for(int i=4; i<=N; i++){
            Sn[i] = a * Sn[i-1] + b;
        }
        System.out.println(Sn[N]);
    }
    public static void minus(char s){
        if(s == 'A') A.pop();
        if(s == 'B') B.pop();
        if(s == 'C') C.pop();
    }
    public static void plus(char s, int v){
        if(s == 'A') A.addFirst(v);
        if(s == 'B') B.addFirst(v);
        if(s == 'C') C.addFirst(v);
    }
    public static int getStack(char s){
        if(s == 'A'){
            return Optional.ofNullable(A.peek()).orElse(31);
        }
        if(s == 'B'){
            return Optional.ofNullable(B.peek()).orElse(31);
        }
        if(s == 'C'){
            return Optional.ofNullable(C.peek()).orElse(31);
        }
        return 31;
    }

}
