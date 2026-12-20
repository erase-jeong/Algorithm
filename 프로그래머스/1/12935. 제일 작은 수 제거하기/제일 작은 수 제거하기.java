class Solution {
    public int[] solution(int[] arr) {
        int n=arr.length;
        //0. 길이가 0일때 예외처리
        if(arr.length==1){
            return new int[]{-1};
        }
        
        //1.최솟값 찾기
        int min=arr[0];
        for(int a :arr){
            min=Math.min(min,a);
        }
        
        //2.최솟값을 제외하고 정답 배열에 담기
        int idx=0;
        int[] answer=new int[n-1];
        for(int a : arr){
            if(a==min) continue;
            answer[idx++]=a;
        }
        
        return answer;
    }
}