import java.util.*;

class Solution {
    public String[] solution(String[][] plans) {
        List<String> ansList=new ArrayList<>();
        Stack<Node> st=new Stack<>();
        
        //1.시간을 분으로 통일한다.
        for(int i=0;i<plans.length;i++){
            String time=plans[i][1];
            String[] timeArr=time.split(":");
            
            int newTime=Integer.parseInt(timeArr[0])*60+Integer.parseInt(timeArr[1]);
            plans[i][1]=String.valueOf(newTime);
        }
        
        //2.시작 시간을 기준으로 오름차순 정렬한다.
        Arrays.sort(plans, (a,b)-> Integer.compare(Integer.parseInt(a[1]), Integer.parseInt(b[1])));
        
        //3.시작 시간을 기준으로 오름차순 정렬한다.
        for(int i=0;i<plans.length-1;i++){
            int nowEnd=Integer.parseInt(plans[i][1])+Integer.parseInt(plans[i][2]); //현재 끝나는 시간
            int nextStart=Integer.parseInt(plans[i+1][1]); //다음 시작하는 시간
             
            // 현재 과제를 완료할 수 있는 경우
            if(nowEnd<=nextStart){ 
                ansList.add(plans[i][0]);
                int available=nextStart-nowEnd;
                
                // 남는 시간 동안 중단했던 과제를 수행한다.
                while(available>0 && !st.isEmpty()){ 
                    Node sb=st.pop();
                    
                    //중단했던 과제를 완료할 수 있는 경우
                    if(available>=sb.remaining){
                        available-=sb.remaining;
                        ansList.add(sb.subject);
                        
                    }else{ //중단했던 과제를 완료할 수 있는 경우
                        sb.remaining-=available;
                        st.push(new Node(sb.subject, sb.remaining));
                        available=0;
                   }
                }
                
            }else{
                int remaining=nowEnd-nextStart;
                st.push(new Node(plans[i][0],remaining));
            }
        }
        
        //4. 마지막 과제를 처리한다.
        ansList.add(plans[plans.length-1][0]);
        
        //5. 중단했던 과제를 모두 완료한다.
        while(!st.isEmpty()){
            Node p=st.pop();
            ansList.add(p.subject);
        }
        
        return ansList.toArray(new String[0]);
    }
    
    class Node{
        String subject;
        int remaining;
        
        Node(String subject, int remaining){
            this.subject=subject;
            this.remaining=remaining;
        }
    }
    
}
/*
남은 작업 시간 = 전체 소요 시간 - 실제로 작업한 시간
int remaining=playTime-(nextStart-nowStart);
int remaining=playTime-nextStart+nowStart;
int remaining=nowStart+playTime-nexStart;
int remaining=nowEnd-nextStart;
*/