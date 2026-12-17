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
        
        // str = "10 6 6\r\n" + //
        //                 "9 15 4 4 1 5 19 14 20 5\r\n" + //  
        //                 "1 3\r\n" + //
        //                 "2 5\r\n" + //
        //                 "4 9\r\n" + //
        //                 "6 2\r\n" + //
        //                 "7 8\r\n" + //
        //                 "6 10";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }

    static List<Group> list = new ArrayList<>();

    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0].split(" ")[0]);
        int M = Integer.parseInt(args[0].split(" ")[1]);
        int K = Integer.parseInt(args[0].split(" ")[2]);

        //즉 N명의 노드(아이들)과 M개의 간선(친구 관계)에서 K개의 간선 지남 횟수 중 최대 사탕 수 출력.

        //그리디하게 되는 거 아닌가? 
        //a-b-c-d 가 연결되어있으면 cost가 4,얻는 양은 각각의 sum. 즉 sum/4. 아닌가. 고립된 노드 뭉치? 를 하나의 노드로 보면 될 거 같은데.

        //양방향 노드와 노드 그룹의 sum. 
        //field 를 start end 잡고.. 아니지 1-3,  1-8, 1000-8, 2051-1000 이런식으로 사실상 랜덤한 숫자가 연결됨.
        // sum 으로 구간을 잡아
        //합치면 start, end를 min,m..
        //노드-간선-노드 의 집합을 그룹으로 세그먼트로 만드는 방법. 각각 Node가 boolean 배열을 갖고있으면?

        //자 필요한 기제. 클래스에서 결국 SUM이 높은 순서대로 정렬.
        //신규 생성
        //신규에서 간선이 하나 생길 경우 어떻게 처리할 것인가?
        
        //초기 1,2,...N까지 각각 클래스 만듬
        // 2-3이 연결임 
        //2 또는 3..이거는 점점 작은 거 or 큰거에만 편입되도록 하는 룰을 지정하면 될듯.
        //그러면 부모라는 한 정점 밑으로 몰리겠네
        //    [p1]               [p3]
        //  [s2] [s3]  =>   [p1] [p2] [3]
 

        int[] candies = Arrays.stream(args[1].split(" ")).mapToInt(v -> Integer.parseInt(v)).toArray();
        
        list.add(new Group(0, 0)); //빈 그룹
        for(int i=1;i<=N; i++){
            Group group = new Group(i, candies[i-1]);
            list.add(group);
        }

        for(int idx=2; idx<2+M; idx++){
            String[] row = args[idx].split(" ");
            int friendA = Integer.parseInt(row[0]);
            int friendB = Integer.parseInt(row[1]);
            
            Group left = list.get(Math.min(friendA, friendB));
            Group right = list.get(Math.max(friendA, friendB));

            
            left.getParentWithUpdate(list, left, right);
        }
        
        
        //List<int[]> avgSum = new ArrayList<>(); // [value, cost, avg]로 3 , 
        // [100,2,50], [100,1,100][100,1,100] [50,2,25]
        // 100코스트 1000 value, 평균10
        // 50코스트로 600 value, 평균 12
        // 제한 100,  평균이 높은것부터 = 아님
        //           그럼 value가 높은것?
        // 20코스트로 1000
        // 30코스트로 1001 
        // 10코스트로 499
        // 제한 30.  높은것부터? 아님. DP가 들어가야함. 냅색.
        
        //dp[a][b] = a명을 선택해서, b무게로  얻을 수 있는 최대 사탕 수
        // int[][] dp = new int[N+1][K+1];  // [30001][3001] int  90,000,000 9천만 사이즈 * int4 360,000,000 
        //360,000,000 B
        //360,000 KB
        //360 MB

        boolean[] visit = new boolean[N+1]; //n번을 방문했는가. 그루핑에 추가했는가
        List<int[]> groupList = new ArrayList<>();

        for(int i=N; i>0; i--){ //꼴찌부터 완전탐색. 다만 깊이 들어간 경우 방문하여 패스 
            if(visit[i]) continue; //부모로 찾아봄.    
            int[] c = list.get(i).getCandies(K, list, visit);
            if(c[1] == -1) continue;
            groupList.add(c); //[캔디량,사이즈];
        }

        int groupSize = groupList.size();

        //사이즈 작고, 캔디량 많은 순.
        Collections.sort(groupList, (o1, o2) -> {
            if(o1[1]==o2[1]) return o2[0]-o1[0]; //정수 플로우 안나겠지? compare로할까..흠
            return o1[1] - o2[1];
        });  
        // for(int i=0; i<groupSize; i++){
        //     System.out.print("그룹 캔디량 : ");
        //     System.out.println(groupList.get(i)[0] +" , 사이즈: "+ groupList.get(i)[1]);
        //     System.out.println("=====================");
        // }

        int[][] dp = new int[groupSize+1][K+1]; 
        for(int i=0; i<groupSize; i++){
            int[] c = groupList.get(i);
            // c[0] 캔디량, c[1] 사이즈
            int candy = c[0];
            int s = c[1];
            
            for(int j=1; j<K; j++){ //공명 제한 케이스
                dp[i+1][j] = dp[i][j]; //안 고른다: 이전 행의 같은 용량 값
                if(j >= s){ //고른다: 용량이 s 이상 남아 있을 때만
                    dp[i+1][j] = Math.max(dp[i+1][j], dp[i][j-s] + candy);
                }
            }
        }
        System.out.println(dp[groupSize][K-1]);
        
    }

}
class Group {
    int id;
    int parent;
    int candies;
    int size;

    public Group(int id, int candies){
        this.id = id;
        this.parent = id; //초기 부모 = 자기자신 = 간선없음
        this.candies = candies;
        this.size = 1; //사이즈
    }

    public int[] getCandies(int K, List<Group> list, boolean[] visit) {
        int curP = this.parent;
        boolean find = false;
        int resultCandy = -1;
        int resultSize = 1;

        while(!find){
            Group curGrp = list.get(curP);
            //방문한 거를 밟으면 기방문 그룹, break.
            if(visit[curGrp.id]){
                return new int[]{-1,-1};
            }
            visit[curGrp.id] = true; //방문처리.
            if(curGrp.id == curGrp.parent){ //최상위 부모
                find = true;
                resultCandy = curGrp.candies;
                resultSize = curGrp.size;
                break;
            }
            curP = curGrp.parent; 
        }

        if(K <= size) return new int[]{-1,resultSize} ;
        return new int[]{resultCandy, resultSize};
    }
    public int findRoot(List<Group> list, int id){
        int root = id;
        while(list.get(root).parent != root){ //부모가 자기 자신이면 최종 부모
            root = list.get(root).parent;
        }
        //지나온 거 부모를 최종 부모로 바꿔서 다음 짧게 탐색
        while(list.get(id).parent != root){
            int next = list.get(id).parent;
            list.get(id).parent = root;
            id = next;
        }
        return root;
    }


    public void getParentWithUpdate(List<Group> list, Group current, Group relation){
        int rootA = findRoot(list, current.id);
        int rootB = findRoot(list, relation.id);
        if(rootA == rootB) return; //이미 같은 덩어리

        Group parent = list.get(Math.min(rootA, rootB));
        Group child = list.get(Math.max(rootA, rootB));

        child.parent = parent.id;
        parent.size += child.size;       //1명이 아니라 덩어리 전체 인원
        parent.candies += child.candies; //덩어리 전체 사탕
    }
}

