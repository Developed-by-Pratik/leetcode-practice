class Solution {
  public List<List<Integer>> threeSum(int[] nums) {

    // Brute Force
    // T : O(n^3)
    // S : O(k) - sorting k unique triplets

    // Set<List<Integer>> set = new HashSet<>();

    // for (int i = 0; i < nums.length - 2; i++) {
    //     for (int j = i + 1; j < nums.length - 1; j++) {
    //         for (int k = j + 1; k < nums.length; k++) {

    //             if (nums[i] + nums[j] + nums[k] == 0) {

    //                 List<Integer> triplet = new ArrayList<>(
    //                     List.of(nums[i], nums[j], nums[k])
    //                 );

    //                 Collections.sort(triplet);
    //                 set.add(triplet);

    //             }
    //         }
    //     }
    // }

    // return new ArrayList<>(set);

    // Better Solution : Hashing Approach
    // T : O(n^2)
    // S : O(n + k)

    // Set<List<Integer>> set = new HashSet<>();

    // for (int i = 0; i < nums.length - 1; i++) {

    //     Set<Integer> seen = new HashSet<>();

    //     for (int j = i + 1; j < nums.length; j++) {

    //         int third = -(nums[i] + nums[j]);

    //         if (seen.contains(third)) {
    //             List<Integer> list = new ArrayList<>(
    //                 List.of(nums[i], nums[j], third)
    //             );

    //             Collections.sort(list);
    //             set.add(list);
    //         }

    //         seen.add(nums[j]);
    //     }
    // }

    // return new ArrayList<>(set);

    // Optimal Solution : Sorting + Two Pointers
    // T : O(n^2)
    // S : O(1) - excluding output and sorting space

    Arrays.sort(nums);

    List<List<Integer>> result = new ArrayList<>();

    for (int i = 0; i < nums.length - 2; i++) {

      // Skip duplicate i values
      if (i > 0 && nums[i] == nums[i - 1]) {
        continue;
      }

      int left = i + 1;
      int right = nums.length - 1;

      while (left < right) {

        int sum = nums[i] + nums[left] + nums[right];

        if (sum == 0) {

          result.add(List.of(nums[i], nums[left], nums[right]));

          left++;
          right--;

          // Skip duplicate left values
          while (left < right && nums[left] == nums[left - 1]) {
            left++;
          }

          // Skip duplicate right values
          while (left < right && nums[right] == nums[right + 1]) {
            right--;
          }

        } else if (sum < 0) {
          left++;
        } else {
          right--;
        }
      }
    }

    return result;
  }
}
