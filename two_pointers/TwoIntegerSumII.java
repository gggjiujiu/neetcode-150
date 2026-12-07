public class TwoIntegerSumII {
  // Time complexity: O(n)
  // Space complexity: O(1)
  // n: numbers.length
  public int[] twoSum(int[] numbers, int target) {
    int len = numbers.length;
    int startIdx = 0;
    int endIdx = len - 1;

    while (startIdx < endIdx) {
      int sum = numbers[startIdx] + numbers[endIdx];
      if (sum == target)
        return new int[] {startIdx + 1, endIdx + 1};
      if (sum < target) {
        startIdx++;
      } else {
        endIdx--;
      }
    }

    return new int[] {};
  }
}
