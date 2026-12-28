import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        //초기세팅
        int totalTime=0;
        int averageTime=0;
        int currentTime=0;
        
        //배열 정렬하기
        Arrays.sort(jobs, (a,b)->{
            return Integer.compare(a[0], b[0]);
        });
        //이렇게만 하고 a[1], b[1] 기준으로는 정렬 안해도 괜찮?
        
        //대기 큐
        //[배열번호, 시작시간, 실행시간]
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            if(a[2]==b[2]) return Integer.compare(a[1], b[1]);
            if(a[1]==b[1]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[2],b[2]);
        });
        
        for(int i=0;i<jobs.length;i++){
            if(pq.isEmpty()){
                pq.offer(new int[]{i, jobs[i][0], jobs[i][1]});
            }else{
                //큐에 있는걸 꺼낸다.
                int[] p=pq.poll();
                int time=0;
                int number=p[0];
                int startTime=p[1];
                int executionTime=p[2];
                
            }
        }
        
        //현재 시간은 뭘로 측정을 해야할까? 그것이 고민이다.
        //int 
        
        averageTime=totalTime/3;
        return averageTime;
        //return answer;
    }
}