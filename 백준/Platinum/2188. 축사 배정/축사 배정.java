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
        
        // str = "3 3\r\n" + //
        //                 "2 1 2\r\n" + //
        //                 "2 1 3\r\n" + //
        //                 "1 2";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0].split(" ")[0]);
        int M = Integer.parseInt(args[0].split(" ")[1]);

        int[] map = new int[M+1];
        Arrays.fill(map, -1);
        
        //n번째 cow가 m번 축사에 들어간 적 있음. 즉 반복 방지?
        
        Map<Integer,List<Integer>> cowMap = new HashMap<>();


        for(int i=0; i<N; i++){
            int cowNum = i+1;
            String[] row = args[cowNum].split(" ");
            
            List<Integer> house = new ArrayList<>();

            int want =  Integer.parseInt(row[0]);
            for(int j=1; j<=want; j++){
                house.add(Integer.parseInt(row[j]));
            }
            cowMap.put(cowNum, house);
            //cowNum이 가고싶은 축사 house (List)
        }

        // boolean[][] visit = new boolean[N+1][M+1];
        for(int i=1; i<=N; i++){
            int cow = i;
            boolean[] visit = new boolean[M+1];
            getAnotherHouse(cow, map, visit, cowMap);
        }
        int result = (int) Arrays.stream(map).filter(value -> {return value!=-1;}).count();
        System.out.println(result);
    }
    public static boolean getAnotherHouse(int cow, int[] map, boolean[] visit, Map<Integer,List<Integer>> cowMap){
        List<Integer> houseList = cowMap.get(cow);
        for(int house : houseList){
            if(visit[house]){ 
                continue;
            } //방문한 적 있음

            visit[house] = true; //불가능도 갔다고 판단

            if(map[house] != -1) { //방문한 소가 있음
                int prevCow = map[house];
                if(!getAnotherHouse(prevCow, map, visit, cowMap)){ // false면 이 축사 사용 불가능  //true면 
                    continue;
                }
            }
            map[house] = cow;
            return true;
        }
        return false;
    }
    //200개의 소가 200개의 축사를 200 199 198 197..순서로 row를 갖고있다치자
    //1: 200에 들어감
    //2: 200 => 1을 199로 보내고 200 진입
    //3: 200 => 2를 199로 보내기 위해 1을 198로 보내고 ..
    
}

