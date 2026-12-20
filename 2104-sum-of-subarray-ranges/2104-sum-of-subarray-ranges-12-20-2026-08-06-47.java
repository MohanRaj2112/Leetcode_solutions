class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long count = 0;
        
        for(int i = 0; i < n; i++){
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for(int j = i; j < n; j++){
                max = Math.max(max , nums[j]);
                min = Math.min(min , nums[j]);
                
                count += max - min;

            }
        }
        return count;
    }
}