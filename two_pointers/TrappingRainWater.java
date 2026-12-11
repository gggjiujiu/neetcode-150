public class TrappingRainWater {
  // Time complexity: O(n)
  // Space complexity: O(n)
  // n: height.length
  public int trap(int[] height) {
    int numOfBars = height.length;
    int[] leftMaxAry = new int[numOfBars];
    int[] rightMaxAry = new int[numOfBars];
    leftMaxAry[0] = 0;
    rightMaxAry[numOfBars - 1] = 0;
    int leftMax = 0;
    int rightMax = 0;
    for (int i = 1; i < numOfBars; i++) {
      int preBarHeight = height[i - 1];
      if (preBarHeight > leftMax) {
        leftMaxAry[i] = preBarHeight;
        leftMax = preBarHeight;
      } else {
        leftMaxAry[i] = leftMax;
      }

      int postBarHeight = height[numOfBars - i];
      if (postBarHeight > rightMax) {
        rightMaxAry[numOfBars - i - 1] = postBarHeight;
        rightMax = postBarHeight;
      } else {
        rightMaxAry[numOfBars - i - 1] = rightMax;
      }
    }

    int totalTrappedWater = 0;
    for (int i = 1; i < numOfBars; i++) {
      int trappedWater = Math.max(0, Math.min(leftMaxAry[i], rightMaxAry[i]) - height[i]);
      totalTrappedWater += trappedWater;
    }

    return totalTrappedWater;
  }
}
