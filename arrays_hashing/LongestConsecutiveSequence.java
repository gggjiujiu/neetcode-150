import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
  // Time complexity: O(n)
  // Space complexity: O(n)
  // n: number of elements in nums
  public int longestConsecutive(int[] nums) {
    Set<Integer> intSet = new HashSet<>();
    for (int num : nums) {
      intSet.add(num);
    }

    int maxLen = 0;
    for (Integer num : intSet) {
      if (!intSet.contains(num - 1)) {
        int len = 1;
        int seqNum = num + 1;
        while (intSet.contains(seqNum)) {
          len++;
          seqNum++;
        }
        if (len > maxLen) {
          maxLen = len;
        }
      }
    }

    return maxLen;
  }
}
