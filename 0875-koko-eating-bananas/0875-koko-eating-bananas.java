class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;

        for(int pile:piles){
            right = Math.max(right, pile);
        }
        while(left <= right){
            int mid = left + (right-left)/2;
            long sum = 0;

            for(int pile:piles){
                sum += (pile + (long)mid-1)/mid;
            }

            if(sum > h){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return left;
    }
}