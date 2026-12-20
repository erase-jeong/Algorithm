class Solution {
    public long solution(int price, int money, int count) {
        long answer = -1;
        long total=0;
        for(int i=1;i<=count;i++){
            total+=price*i;
        }
        
        return Math.max(total-money, 0);
    }
}