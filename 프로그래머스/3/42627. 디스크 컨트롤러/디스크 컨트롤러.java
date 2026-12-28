import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        //초기세팅
        int time=0;
        int i=0;
        int total=0;
        int count=0;
        
        //배열 정렬하기
        Arrays.sort(jobs, (a,b)->{
            return Integer.compare(a[0], b[0]);
        });
        
        
        //대기 큐 : [배열번호, 시작시간, 실행시간]
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->{
            if(a[2]==b[2]) return Integer.compare(a[1], b[1]);
            //if(a[1]==b[1]) return Integer.compare(a[0], b[0]);
            return Integer.compare(a[2],b[2]);
        });
        
        
        while(count<jobs.length){ //모든 작업을 완료하지 않았다면
            //현재 시간까지 요청된 작업을 큐에 추가
            while(i<jobs.length && jobs[i][0]<=time){
                pq.offer(new int[]{i, jobs[i][0], jobs[i][1]});
                i++;
            }
            
            //실행할 작업이 없다면
            if(pq.isEmpty()){ //pq가 비어있다면
                time=jobs[i][0];
            }else{
                //소요 시간이 가장 짧은 작업 꺼내기
                int[] job=pq.poll();
                
                //작업 실행
                time+=job[2];
                
                //반환 시간 누적
                total+=time-job[1];
                
                //완료한 작업 수 증가
                count++;
            }
        }

        //현재 시간은 뭘로 측정을 해야할까? 그것이 고민이다.
        return total/jobs.length;
    }
}