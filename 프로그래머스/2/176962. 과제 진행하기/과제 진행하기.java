import java.util.*;

class Solution {
    public String[] solution(String[][] plans) {
        String[] answer = {};
        List<String> ansList=new ArrayList<>();
        Stack<Node> st=new Stack<>();
        
        //1.시간을 분으로 통일한다.
        for(int i=0;i<plans.length;i++){
            String time=plans[i][1];
            String[] timeArr=time.split(":");
            int newTime=Integer.parseInt(timeArr[0])*60+Integer.parseInt(timeArr[1]);
            plans[i][1]=String.valueOf(newTime);
        }
        
        //2.정렬을 수행한다.
        Arrays.sort(plans, (a,b)-> Integer.compare(Integer.parseInt(a[1]), Integer.parseInt(b[1])));
        
        //3.배열을 순회하면서 하나씩 처리한다.
        for(int i=0;i<plans.length-1;i++){
            int nowEnd=Integer.parseInt(plans[i][1])+Integer.parseInt(plans[i][2]); //현재 끝나는 시간
            int nextStart=Integer.parseInt(plans[i+1][1]); //다음 시작하는 시간
             
            if(nowEnd<=nextStart){ //현재 끝나는 시간이 다음작업 시작시간보다 빨리 끝난다면? -> 공백이 존재한다.
         
                ansList.add(plans[i][0]);  //현재 작업을 완료하고, 정답 리스트에 과목명을 넣는다.
                
                //스택에 있는거 마저 꺼내서 작업함
                int available=nextStart-nowEnd; //이용가능한 시간
                while(available>0 && !st.isEmpty()){ //이 시간동안 스택에 있는 작업 꺼내서 사용한다.
                    //이용가능한 시간은 있지만, 스택에서 꺼낼 과제가 없다면? ->
                    //종료조건 : 시간을 다 쎴을 때
                    Node sb=st.pop(); //스택에 있는 작업을.
                    
                    //과제를 끝낼 수 있는가의 유무로 판단하기
                    if(available>=sb.remaining){
                        //현재 작업(스택에서 꺼낸거)를 종료한다.
                        //available=0;
                        available-=sb.remaining; //이렇게하면 available도 0이 되고, while도 자동으로 종료
                        ansList.add(sb.subject);
                        
                    }else if(available<sb.remaining){
                        //이건 예를 들어 이용가능한 시간이 10시간인데, 스택에 들어있는 작업의 남은 시간이 14시간이다.
                        //이럴경우에는 10-14=-4 , 근데 일단은 remaining에서 available까지는 사용가능한 꼴이 되는 것이므로
                        sb.remaining-=available;
                        st.push(new Node(sb.subject, sb.remaining));
                        available=0; //or break //이용가능한 시간을 전부 사용함
                   }
                    
                    //available-sb.remaining>0 // 현재 작업을 다 끝내고 
                    
                }
                
            }else if(nowEnd>nextStart){
                //현재작업이 다음시작보다 늦게끝나는 경우
                //ex. 현재작업 : 20에 끝남. 다음시작: 15에 시작함
                //현재 하고 있던 작업까지는 저장해서 담아두고, 바로 다음 작업에 의해서 인터셉터가 걸린다(?)
                /*
                현재 작업 시작시간 : 10, 걸리는 시간 : 10
                다음 작업 시작시간 : 15
                nowEnd-nextStart>0 
                이렇게되면 어떻게 되는걸 의미하느냐
                20-15=5 , 5만큼의 작업을 했다.
                
                현재 작업 시작시간 : 12, 걸리는 시간 : 8
                다음 작업 시작시간 : 15
                20-15=5 -> 5만큼의 작업을 한거냐? -> 그건 아님
                현재작업시작시간과 다음작업 시작시간 사이의 3. 이 동안 작업을 한거잖아.
                
                이거 말고 그 위에같은 경우에는 nowEnd<=nextStart
                이니깐 어차피 현재 작업이 다음작업 시작하기 전에 다 끝나져있으니깐 별로 신경을 쓸 필요가 없게 되는거야.
                시작시간을 기준으로 보면되나? 그러면? 
                plans[i+1][1]-plans[i][1] -> 사용가능한 시간이 나온다. 이 시간동안은 시간을 다 쓰는 것이다.
                */
                
                int remaining=Integer.parseInt(plans[i][2])-(Integer.parseInt(plans[i+1][1])-Integer.parseInt(plans[i][1]));
                st.push(new Node(plans[i][0],remaining));
            }
            
        }
        
        //마지막 과제를 처리한다.
        ansList.add(plans[plans.length-1][0]);
        
        //77. 처리못한 것들은 한꺼번에 처리한다.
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