class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        Arrays.sort(bobSizes);

        int sumA = 0;
        for(int nums:aliceSizes){
            sumA += nums;
        }

        int sumB = 0;
        for(int nums:bobSizes){
            sumB += nums;
        }

        

        
        int[] ans = new int [2];


        for(int x : aliceSizes) {
            int y = x + (sumB - sumA)/2;
            ans [0] = x;
            int left = 0;
            int right = bobSizes.length-1;
            
            while(left <= right){
                int mid = left + (right-left)/2;

                if(bobSizes[mid] == y){
                    ans[1] = bobSizes[mid];
                    return ans;
                } else if(bobSizes[mid] < y){
                    left = mid+1;
                }else {
                    right = mid-1;
                }
            }
        }
        return ans;
    }
}