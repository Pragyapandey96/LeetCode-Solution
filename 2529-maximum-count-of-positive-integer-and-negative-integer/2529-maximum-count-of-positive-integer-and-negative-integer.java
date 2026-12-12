class Solution {
    public int maximumCount(int[] nums) {
        int left = 0;
        int right = nums.length-1;

        int index = nums.length;

        while(left <= right){
            int mid = left + (right-left)/2;

            if(nums[mid] >= 0){
                index = mid;
                right = mid-1;
            } else {
                left = mid + 1;
            }
        }
        int countN = index;

        left = 0;
        right = nums.length - 1;
        index = nums.length;

        while(left <= right){
            int mid = left + (right-left)/2;

            if(nums[mid] > 0){
                index = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        int countP = nums.length-index;


        return Math.max(countP, countN);
    }
}