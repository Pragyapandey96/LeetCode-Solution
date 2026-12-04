class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if(((long)m*k) > n){
            return -1;
        }

        int min = bloomDay[0];
        int max = bloomDay[0];

        for(int bloom:bloomDay){
            min = Math.min(min, bloom);
            max = Math.max(max, bloom);
        }

        int low = min;
        int high = max;

        int ans = -1;

        while(low <= high){
            int mid = low + (high-low)/2;

            if(isPossible( bloomDay, mid, m, k)){
                ans = mid;
                high = mid-1;
            } else {
                low = mid+1;
            }
        }
        return ans;
    }

    private boolean isPossible(int[] bloomDay, int day, int m, int k){
        int counter = 0;
        int bouquet = 0;

        for(int bloom:bloomDay){
            if(bloom <= day){
                counter++;
            }else {
                bouquet += counter/k;
                counter = 0;
            }
        }
        bouquet += counter/k;

        if(bouquet >= m){
            return true;
        }
        else {
            return false;
        }
    }
}