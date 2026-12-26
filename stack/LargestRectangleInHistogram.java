import java.util.Stack;

public class LargestRectangleInHistogram {
  // Time complexity: O(n)
  // Space complexity: O(n)
  public int largestRectangleArea(int[] heights) {
    int n = heights.length;
    int[] leftmost = new int[n];
    int[] rightmost = new int[n];
    Stack<Integer> stack = new Stack<>();

    for (int i = 0; i < n; i++) {
      leftmost[i] = -1;
      while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
        stack.pop();
      }

      if (!stack.isEmpty()) {
        leftmost[i] = stack.peek();
      }

      stack.push(i);
    }

    stack.clear();

    for (int i = n - 1; i >= 0; i--) {
      rightmost[i] = n;
      while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
        stack.pop();
      }

      if (!stack.isEmpty()) {
        rightmost[i] = stack.peek();
      }

      stack.push(i);
    }

    int maxArea = 0;
    for (int i = 0; i < n; i++) {
      int left = leftmost[i] + 1;
      int right = rightmost[i] - 1;
      int area = heights[i] * (right - left + 1);
      maxArea = Math.max(maxArea, area);
    }

    return maxArea;
  }
}
