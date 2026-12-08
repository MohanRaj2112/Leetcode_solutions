class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n  = nums.length;

        long min1 = Long.MAX_VALUE;
        int min2 = 0;
        long sum1 = 0;
        long sum2 = 0;

        for(int num : nums){
            sum2 += num;
        }

        for(int i = 0; i < n; i++) {
            sum1 += nums[i];

            long l = sum1 / (i + 1);
            long r = 0;

            if( i < n-1){
               r = (sum2 - sum1) / (n - i - 1);
            }

            long abs = Math.abs(l - r);

            if(min1 > abs){
               min1 = abs;
               min2 = i;
            }
             
        }
        return min2;

    }
}