class Solution {
    public List<Integer> majorityElement(int[] nums) {

        // Brute Force 
        // T : O(n^2)
        // S : O(1)

        // List<Integer> result = new ArrayList<>();
        // for (int i = 0; i < nums.length; i++) {
        //     int element = nums[i];
        //     int count = 0;
        //     for (int j = 0; j < nums.length; j++) {
        //         if (nums[i] == nums[j]) count++;
        //     }
        //     if (count > nums.length / 3 && !result.contains(element)) {
        //         result.add(element);
        //     }
        // }
        // return result;


        // Better Solution
        // T : O(n)
        // S : O(n)

        // Map<Integer, Integer> map = new HashMap<>();
        // List<Integer> result = new ArrayList<>();

        // for (int i = 0; i < nums.length; i++) {
        //     map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        // }

        // for (int key : map.keySet()) {
        //     if (map.get(key) > nums.length / 3) {
        //         result.add(key);
        //     }
        // }

        // return result;


        // Optimal Solution
        // T : O(n)
        // S : O(1)

        List<Integer> result = new ArrayList<>();

        int count1 = 0;
        int count2 = 0;

        int element1 = 0;
        int element2 = 0;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == element1) {
                count1++;
            } else if (nums[i] == element2) {
                count2++;
            } else if (count1 == 0) {
                count1 = 1;
                element1 = nums[i];
            } else if (count2 == 0) {
                count2 = 1;
                element2 = nums[i];
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == element1) {
                count1++;
            } else if (nums[i] == element2) {
                count2++;
            }
        }

        if (count1 > nums.length / 3) {
            result.add(element1);
        }

        if (count2 > nums.length / 3) {
            result.add(element2);
        }

        return result;
        
    }
}