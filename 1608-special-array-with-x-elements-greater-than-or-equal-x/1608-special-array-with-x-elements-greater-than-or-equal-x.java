class Solution {
    public int specialArray(int[] nums) {

        int left = 0;
        int right = nums.length;

        while(left <= right) {

            int mid = left + (right - left) / 2;

            int count = 0;

            // Count elements >= mid

            for(int num:nums){
                if(num >= mid){
                    count++;
                }
            }

            if(count == mid) {
                return mid;
            }
            else if(count > mid) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return -1;
    }
}