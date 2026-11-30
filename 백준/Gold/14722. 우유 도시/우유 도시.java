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
        //                 "0 1 0 0 0\r\n" + //
        //                 "1 2 1 1 1\r\n" + //
        //                 "2 0 1 2 0\r\n" + //
        //                 "0 0 0 0 1\r\n" + //
        //                 "1 1 1 1 2";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]);
        
        int[][] map = new int[N][N];
        
        for(int i=1; i<=N; i++){
            String[] m = args[i].split(" ");
            int[] nmap = Arrays.stream(m).mapToInt(value -> Integer.parseInt(value)).toArray();
            map[i-1] = nmap;
        }
        //즉 [y][x]로 올 수 있는 경로인 [y-1][x], [y][x-1]의 경로에서 [y][x]로 왔을 때의 점수중 최고점을 선택

        //시작에 0을 만나지 않으면 마시지도 않음.
        //1. 좌 or 우 
        int[][] countMap = new int[N][N]; //최고 마신 수
        int[][] drinkMap = new int[N][N]; //마신 경우. (마신걸 토대로 역추적해서 마셔야하는 음료 체크)
        
        Arrays.stream(drinkMap).forEach(t -> Arrays.fill(t, -1));

   


        boolean isFirst = true;
    
        //[n][n]이 최종 답. sysout(map[n][n])
        for(int i=0; i<N; i++){
            for(int j=0; j<N; j++){
                int cur = map[i][j];
                if(isFirst){
                    if(cur == 0){
                        countMap[i][j]++;
                        drinkMap[i][j]=0; //0을 마심.
                        isFirst = false;
                    }
                    continue;
                }

                if(i>0){ //위에서 올 수 있음 : 남향
                    int upToNext = DRINK(drinkMap[i-1][j]);
                    if(cur == upToNext){//마실 수 있음
                        if(countMap[i-1][j]+1 > countMap[i][j]){
                            drinkMap[i][j] = cur;
                            countMap[i][j] = countMap[i-1][j]+1;
                        }
                    }else{ //마실 수 없으면
                        if(countMap[i-1][j] > countMap[i][j]){ //그래도 위가 더 좋으면
                            drinkMap[i][j] = drinkMap[i-1][j];
                            countMap[i][j] = countMap[i-1][j];
                        }
                    }
                }

                if(j>0){
                    int leftToNext = DRINK(drinkMap[i][j-1]);
                    if(cur == leftToNext){//마실 수 있음
                        if(countMap[i][j-1]+1 > countMap[i][j]){
                            drinkMap[i][j] = cur; //마심
                            countMap[i][j] = countMap[i][j-1]+1;
                        }
                    }else{ //마실 수 없으면
                        if(countMap[i][j-1] > countMap[i][j]){ //그래도 왼쪽 더 좋으면
                            drinkMap[i][j] = drinkMap[i][j-1];
                            countMap[i][j] = countMap[i][j-1];
                        }
                    }
                }   
            }
        }
        System.out.println(countMap[N-1][N-1]);
        // Arrays.stream(countMap).forEach(t -> System.out.println(Arrays.toString(t)));
        
    }

    //milk 먹으면 다음 먹을 milk를 내려줌
    public static int DRINK(int milk){
        return (milk+1)%3;
    }
    

    //딸1 초1 바1 딸1
    
}



