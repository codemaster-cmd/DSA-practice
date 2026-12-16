class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        right[n - 1] = 1;

        // Calculate prefix lengths
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate suffix lengths
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int max = 1;

        for (int i = 0; i < n; i++) {

            // Without replacement
            max = Math.max(max, left[i]);

            // Extend left subarray
            if (i > 0) {
                max = Math.max(max, left[i - 1] + 1);
            }

            // Extend right subarray
            if (i < n - 1) {
                max = Math.max(max, right[i + 1] + 1);
            }

            // Connect both subarrays
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                max = Math.max(max,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return max;
    }
}