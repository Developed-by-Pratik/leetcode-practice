class Solution {
    public int majorityElement(int[] nums) {


        // Optimal Solution : Boyer-Moore Voting Algorithm
        // T : O(n)
        // S : O(1)

        int count = 0;
        int element = 0;

        for(int i = 0; i < nums.length; i++) {
            if(count == 0) {
                count = 1;
                element = nums[i];
            } else if(nums[i] == element) {
                count++;
            } else {
                count--;
            }
        }
        return element;


        // T : O(n) S : O(n)
    
        // Map<Integer, Integer> map = new HashMap<>();
        // for (int i = 0; i < nums.length; i++) {
        //     map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        // }
        // for (int key : map.keySet()) {
        //     if (map.get(key) > nums.length / 2) {
        //         return key;
        //     }
        // }
        // return -1;
    }
}