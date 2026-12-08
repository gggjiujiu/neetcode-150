import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
  // n is the number of elements in nums.
  // m is the number of unique triplets returned.
  // Time complexity: O(n^2)
  // Space complexity:
  // O(1), plus sorting space, excluding the output list.
  // O(n) in the worst case for sorting, excluding the output list.
  // O(n + m) including sorting and output, or O(n^2) in the worst case.
  public List<List<Integer>> threeSum(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    for (int i = 0; i < nums.length; i++) {
      if (i + 2 == nums.length)
        break;
      if (i != 0 && nums[i] == nums[i - 1])
        continue;
      int target = -nums[i];
      int left = i + 1;
      int right = nums.length - 1;
      while (left < right) {
        int sum = nums[left] + nums[right];
        if (sum > target) {
          right--;
        } else if (sum < target) {
          left++;
        } else {
          result.add(Arrays.asList(nums[i], nums[left], nums[right]));
          left++;
          right--;
          while (left < right) {
            if (nums[left] == nums[left - 1])
              left++;
            else
              break;
          }
        }
      }
    }

    return result;
  }
}
