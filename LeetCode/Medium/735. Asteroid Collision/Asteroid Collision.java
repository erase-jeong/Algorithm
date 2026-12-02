import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        
        for(int current : asteroids){
            boolean alive=true;

            while(!st.isEmpty() && st.peek()>0 && current<0){
                if(st.peek()<Math.abs(current)){
                    //기존 소행성이 작으면 제거하고, 그 아래와 다시 비교
                    st.pop();
                }else if(st.peek()==Math.abs(current)){
                    //크기가 같으면 둘 다 파괴
                    st.pop();
                    alive=false;
                    break;
                }else{
                    //기존 소행성이 더 크면 현재 소행성만 파괴
                    alive=false;
                    break;
                }
            }

            //충돌 처리가 모두 끝난 뒤, 살아 있으면 추가
            if(alive){
                st.push(current);
            }
        }

        int[] answer=new int[st.size()];
        for(int i=answer.length-1;i>=0; i--){
            answer[i]=st.pop();
        }

        return answer;
    }
}