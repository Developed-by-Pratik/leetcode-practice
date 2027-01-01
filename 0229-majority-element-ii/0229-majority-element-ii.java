class Solution {
    public List<Integer> majorityElement(int[] nums) {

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


        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for (int key : map.keySet()) {
            if (map.get(key) > nums.length / 3) {
                result.add(key);
            }
        }
        return result;
    }
}