class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);
        if(nums.length < 2){
            return 0;
        }
        int maxGap = Integer.MIN_VALUE;

        for(int i=1; i<nums.length; i++){
            if(maxGap < (nums[i] - nums[i-1])){
                maxGap = nums[i] - nums[i-1];
            }
        }
       return maxGap;
    }
}