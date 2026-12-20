import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        if(arr.length==1){
            return new int[]{-1}; //어차피 retrun이 이면 밑에 안가고 종료
        }
        
        //1.최솟값 찾기
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            min=Math.min(min,arr[i]);
        }
        
        //2.최솟값을 제외화고 정답 배열에 담기
        int[] answer=new int[arr.length-1];
        int idx=0;
        
        for(int num:arr){
            if(num==min) continue;
            answer[idx++]=num;
        }
        
        return answer;
    }
}
