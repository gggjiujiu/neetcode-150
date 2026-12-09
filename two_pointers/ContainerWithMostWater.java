public class ContainerWithMostWater {
  // n: number of elements in heights
  // Time complexity: O(n)
  // Space complexity: O(1)
  public int maxArea(int[] heights) {
    int max = 0;
    int left = 0;
    int right = heights.length - 1;

    while (left < right) {
      int amount;
      int width = right - left;
      if (heights[left] < heights[right]) {
        amount = width * heights[left];
        left++;
      } else {
        amount = width * heights[right];
        right--;
      }
      if (amount > max) {
        max = amount;
      }
    }

    return max;
  }
}
