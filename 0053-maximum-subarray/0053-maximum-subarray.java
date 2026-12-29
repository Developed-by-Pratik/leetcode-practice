class Solution {
    public int maxSubArray(int[] nums) {

        int ans = Integer.MIN_VALUE;

        // ==================================================
        // APPROACH 1: BRUTE FORCE
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        // ==================================================

        /*
        for (int i = 0; i < nums.length; i++) {

            int sum = 0;

            for (int j = i; j < nums.length; j++) {

                // Calculate the sum of the current subarray.
                sum += nums[j];

                // Update the maximum subarray sum.
                ans = Math.max(ans, sum);
            }
        }

        return ans;
        */


        // ==================================================
        // APPROACH 2: KADANE'S ALGORITHM (OPTIMIZED)
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        // ==================================================

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            // Add the current element to the running sum.
            sum += nums[i];

            // Update the maximum subarray sum.
            ans = Math.max(ans, sum);

            // Reset if the running sum becomes negative.
            if (sum < 0) {
                sum = 0;
            }
        }

        return ans;
    }
}