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
        //                 "1 2 3 4 5\r\n" + //
        //                 "4\r\n" + //
        //                 "1 3 4 6\r\n" + //
        //                 "2 3\r\n" + //
        //                 "1 1 3 -2\r\n" + //
        //                 "2 3";

        ////////////////////////////////////////////
        
        String[] list = str.split("\r\n");  
        solution(list);
    }
    public static void solution(String[] args) throws IOException {
        int N = Integer.parseInt(args[0]); //수열의 크기
        int[] arr = Arrays.stream(args[1].split(" ")).mapToInt(t -> Integer.parseInt(t)).toArray();
        int M = Integer.parseInt(args[2]); //쿼리 개수 

        StringBuilder sb = new StringBuilder();

        //args[3] ~ args[M+2]; 쿼리구간이고, 분할되는 부분은 1~N개. 즉 최악 10만개.
        //[분할횟수:10만][수열개수:10만] = 메모리 초과?
        
        Node node = new Node(1, N, 1);
        
        
        for(int i=0; i<M; i++){
            int[] q = Arrays.stream(args[i+3].split(" ")).mapToInt(t -> Integer.parseInt(t)).toArray();
            if(q[0]==1){
                node.update(q[1], q[2], q[3]);
            }else if(q[0] == 2){
                sb.append(node.getSum(q[1]) + arr[q[1]-1]).append("\n");
            }
            
        }
        System.out.println(sb.toString().trim());
        // System.out.println(node.toString());
        // System.out.println("좌============");
        // System.out.println(node.getLeft().toString());
        // System.out.println(node.getLeft().getLeft().toString());
        // System.out.println(node.getLeft().getRight().toString());
        // System.out.println(node.getLeft().getLeft().getLeft().toString());
        // System.out.println(node.getLeft().getLeft().getRight().toString());

        // System.out.println("우============");
        // System.out.println(node.getRight().toString());
        // System.out.println(node.getRight().getLeft().toString());
        // System.out.println(node.getRight().getRight().toString());
    
        
    }
    static class Node{
        int start;
        int end;
        int depth;
        long sum;
        Node leftNode;
        Node rightNode;

        public long getSum(int point){ //
            long t = 0L;
            if(this.start==point && this.end==point){
                return this.sum;
            }
            int half = (this.start+this.end)/2;
            if(point <= half){
                t+=this.getLeft().getSum(point);
            }else{
                t+=this.getRight().getSum(point);
            }
            return t + this.sum;
        }

        public void update(int S, int E, int val){
            if(S==start && E==end){ //구간이 맞는 경우
                this.sum+=val;
                return;
            }
            int half = (this.start+this.end)/2;
            if(E<=half){//구간이 left안에 있는 경우
                this.getLeft().update(S, E, val);
            }else if(S>half){ //구간이 right안에 다 있는 경우
                this.getRight().update(S, E, val);
            }else{ //구간이 left, right에 나뉘는 경우 
                this.getLeft().update(S, half, val);
                this.getRight().update(half+1, E, val);
            }
        }

        public Node(int start, int end, int depth){            
            this.start = start;
            this.end = end;
            this.depth = depth;
            this.sum = 0;
            if(start==end){
                return;   
            }
            int half = (start+end)/2;
            this.leftNode = genLeft(start, half, depth+1);
            this.rightNode = genRight(half+1, end, depth+1);
        }
        public Node genLeft(int start, int end,int depth){
            return new Node(start, end, depth);
        }
        public Node genRight(int start, int end,int depth){
            return new Node(start, end, depth);
        }
        public Node getLeft(){
            return this.leftNode;
        }
        public Node getRight(){
            return this.rightNode;
        }

        @Override
        public String toString() {
            String str = "구간 [" + this.start + ", " + this.end + "] :" + this.sum +"  | 좌노드 " + ( this.leftNode==null ? "없음" : "있음" ) + " | 우노드" + (this.rightNode==null ? "없음" : "있음") + ".";
            return str;
        }
    }
    
    /**
     * 수열이 10만.
     * 수열의 크기가 100만
     * 쿼리 개수가 10만.
     */
}



