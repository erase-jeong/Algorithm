import java.util.*;

class Solution {
    public int solution(String[][] book_time) {
        int answer = 0;
        int[][] booking=new int[book_time.length][2];
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        
        //1.String시간을 int로 바꿔서 2차원 배열에 값을 넣는다.
        for(int i=0;i<book_time.length;i++){
            String[] startArr=book_time[i][0].split(":");
            String[] endArr=book_time[i][1].split(":");
            
            booking[i][0]=Integer.parseInt(startArr[0])*60+Integer.parseInt(startArr[1]);
            booking[i][1]=Integer.parseInt(endArr[0])*60+Integer.parseInt(endArr[1]);
        }
        
        //2.배열을 정렬한다.
        Arrays.sort(booking, (a,b)->{
           if(a[0]==b[0]) return Integer.compare(a[1],b[1]);
           return Integer.compare(a[0], b[0]);
        });
        
        //3.예약들을 하나씩 처리한다.
        for(int i=0;i<booking.length;i++){
            int nowStart=booking[i][0];
            int nowEnd=booking[i][1];
            
            if(pq.isEmpty()){
                pq.offer(nowEnd+10);
                answer++;
            }else{ //!pq.isEmpty()
                int lastEnd=pq.peek();
                if(lastEnd<=nowStart){ //정상 작동
                    pq.poll();
                    pq.offer(nowEnd+10);
                }else{
                    pq.offer(nowEnd+10);
                    answer++;
                }
            }
        }
        return answer;
    }
}