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
        
        // str = "145530";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    static int SN = 0;
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]);

        //1. 제일 큰 육각형으로 빼는, 그리디가 맞는가? 아니면 제일 큰 n 대신 n-1 번째 육각형과 다른 육각형을 섞는게 최소인가? 즉. dp해야하나?
        //2. 예제출력 2만 봐도  130 = 1+28+28+28+45. 66,91부터 안뻈음. 

        //0. 육각형 공식은?  1 6, 15, 28, 45, 66. 점화식은?\
        //S1 = = 1=1 / S2 = n=2 =6
        //3부터 2n + 2(n-1) + 2(n-2) +  S(n-1)- (2(n-1)-1)
        //이거를 한번 다 계산해놔.
        //1791보다 큰 정수는 항상 육각수 4개의 합으로 만들 수 있다. 또한, 수가 충분히 크다면 항상 육각수 3개의 합으로 만들 수 있다. 또, 최소 개수는 항상 6 이하이고, 이것이 최소인 N은 11과 26밖에 없다. 답이 6인 가장 큰 N은 26, 5인 가장 큰 N은 130, 4인 가장 큰 N은 146858이다.
        //145530은 269번째 육각수이다. =?> 270번쨰임
        //N <= 100만

        int[] sixix = new int[1001]; //대충 700쯤에서 끝남.
        for(int i=1; i<=1000; i++){
            sixix[i] = general(i, sixix);
        }

        //N이 몇번째인가
        
        int near = findIndex(N, sixix, 0, 720); //가장 가까운인데.. 가장 좌측에서 가까운.으로 하려면 
        
        // 정답지
        // int[] answer = new int[1_000_000]; 4mb
        int[] answer = new int[N+1];
        Arrays.fill(answer, 7);
        // 이제 near보다 커질 수 없음.
        //근데 dp로 그냥 계산하면 되는 거 아닌가?
        //1을 만들 수 있는 최소 육각수 = 1, n을 만들 수 있는 육각수의 최소 개수 = n을  20의 최소 육각수 = 15 1 1 1 1 1 = 6, 6 6 6 1 1 =5  5+1
        // N-1 = 25 육각수 최소 수 + 1  
        // N-6 = 20 육각수 최소 수 + 1  
        // N-15 = 14 육각수 최소 수 + 1 
        answer[0] = 0;
        answer[1] = 1;
        for(int i=2; i<=N; i++){
            int most = findIndex(i, sixix, 0, near); //가장 가까운인데.. 가장 좌측에서 가까운.으로 하려면 
            int tmp = 7;
            for(int j=most; j>0; j--){
                int six = sixix[j];
                tmp = Math.min(tmp, answer[i-six]);
            }
            answer[i] = tmp+1;
        }
        System.out.println(answer[N]);
        

        
        


    }
    public static int findIndex(int n, int[] list, int left, int right){
        if(left==right){ //끝에 도달.
            if(list[left] > n){
                return left-1;
            }
            return left;
        }
        int middle = (left+right)/2;
        int result = list[middle];
        if(n==result){ //육각수
            return middle;
        }
        if(n>result){ //n이 우측에 있음
             return findIndex(n, list, middle+1, right);
        }else{ //n이 좌측에 있음
            return findIndex(n, list, left, middle);
        }
    }
    public static int general(int n, int[] list){
        if(n==1){
            return 1;
        }
        if(n==2){
            return 6;
        }
        int result = 0;
        result += 2*n;
        result += 2*(n-1);
        result += 2*(n-2);
        // result += general(n-1);
        result += list[n-1];
        result += -(2*(n-1)-1);
        
        return result;
    }

    
}