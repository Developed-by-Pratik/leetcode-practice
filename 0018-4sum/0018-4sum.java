class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        // Optimal Solution : Sorting + Two Pointers
        // T : O(n^3)
        // S : O(1) - excluding output and sorting space

        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < nums.length - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }

                int k = j + 1;
                int l = nums.length - 1;

                while (k < l) {

                    long sum = (long) nums[i] + nums[j]
                               + nums[k] + nums[l];

                    if (sum == target) {

                        result.add(new ArrayList<>(
                            List.of(nums[i], nums[j], nums[k], nums[l])
                        ));

                        k++;
                        l--;

                        // Skip duplicate k values
                        while (k < l && nums[k] == nums[k - 1]) {
                            k++;
                        }

                        // Skip duplicate l values
                        while (k < l && nums[l] == nums[l + 1]) {
                            l--;
                        }

                    } else if (sum < target) {
                        k++;
                    } else {
                        l--;
                    }
                }
            }
        }

        return result;
    }
}