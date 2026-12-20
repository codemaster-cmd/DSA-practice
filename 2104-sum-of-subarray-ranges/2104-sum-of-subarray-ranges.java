class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for (int i = 0; i < n; i++) {
         // initially max and min
            int max = nums[i];
            int min = nums[i];

            for (int j = i; j < n; j++) {
            // calculating max min for each subArray
            max = Math.max(max, nums[j]);
            min = Math.min(min, nums[j]);

            // sum of all the subarray ranges
            sum += (max - min);
             }
        }

        return sum;
        
        }
}