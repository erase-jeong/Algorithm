import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[][] lecture=new int[n][2];

        for(int i=0;i<n;i++){
            StringTokenizer st=new StringTokenizer(br.readLine());
            lecture[i][0]=Integer.parseInt(st.nextToken());
            lecture[i][1]=Integer.parseInt(st.nextToken());
        }

        Arrays.sort(lecture, (a,b)->{
            if(a[0]==b[0]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });

        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int count=0;
        //System.out.println("정렬 후 Array : "+ Arrays.deepToString(lecture));

        for(int i=0;i<n;i++){
            if(!pq.isEmpty()){
                int lastEnd=pq.peek();
                if(lastEnd<=lecture[i][0]){
                    pq.poll();
                    pq.offer(lecture[i][1]);
                }else{
                    pq.offer(lecture[i][1]);
                    count++;
                }
            }else{
                pq.offer(lecture[i][1]);
                count++;
            }
            //System.out.println("i : "+i);
            //System.out.println("pq : "+pq);
            //System.out.println("count : "+count);
            //System.out.println();
        }

        System.out.println(count);
    }
}
