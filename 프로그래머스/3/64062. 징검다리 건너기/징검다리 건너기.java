class Solution {
    public int solution(int[] stones, int k) {
        int left=1;
        int right=0;
        int answer = 0;
        
        for(int stone:stones){
            right=Math.max(right, stone);
        }
        
        while(left<=right){
            int mid=left+(right-left)/2;
            int zeroCount=0;
            boolean canCross=true;
            
            //mid명이 건널 수 있는지 검사
            for(int stone : stones){
                if(stone<mid){
                    zeroCount++;
                }else{
                    zeroCount=0;
                }
                
                if(zeroCount==k){
                    canCross=false;
                    break;
                }
            }
            
            if(canCross){
                answer=mid;
                left=mid+1; //가능하니까 더 많은 인원 확인
            }else{
                right=mid-1; //불가능하니까 더 작은 인원 확인
            }    
        }
        
        return answer;
    }
}