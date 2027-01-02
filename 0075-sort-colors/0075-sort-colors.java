class Solution {
    public void sortColors(int[] nums) {

        // Brute Force
        // T : O(n log n)
        // S : O(1)
        // Arrays.sort(nums);

        // Better Solution
        // T : O(n)
        // S : O(1)
        // int count0 = 0, count1 = 0;

        // for(int i = 0; i < nums.length; i++) {
        //     if(nums[i] == 0) {
        //         count0++;
        //     } else if(nums[i] == 1) {
        //         count1++;
        //     }
        // }

        // for(int i = 0; i < count0; i++) {
        //     nums[i] = 0;
        // }
        // for(int i = count0; i < count0+count1; i++) {
        //     nums[i] = 1;
        // }
        // for(int i = count0+count1; i < nums.length; i++) {
        //     nums[i] = 2;
        // }

        // Optimal Solution
        // T : O(n)
        // S : O(1)

        int low = 0, mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if(nums[mid] == 0) {
                int temp  = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                mid++; low++;
            } else if(nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
}