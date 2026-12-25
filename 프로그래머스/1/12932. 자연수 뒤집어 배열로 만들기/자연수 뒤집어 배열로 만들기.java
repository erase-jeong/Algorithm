import java.util.*;

class Solution {
    public int[] solution(long n) {
        //int[] answer = {};
        String str=String.valueOf(n);
        //System.out.println("str :"+str);
        //System.out.println("str.charAt(1) : "+str.charAt(1));
        
        int nn=str.length();
        int[] answer=new int[nn];
        
        for(int i=0;i<nn;i++){
            answer[i]=str.charAt(nn-1-i)-'0';
        }
        return answer;
    }
}