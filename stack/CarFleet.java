import java.util.Arrays;
import java.util.Stack;

public class CarFleet {
  // Time complexity: O(n log n)
  // Space complexity:  O(n)
  public int carFleet(int target, int[] position, int[] speed) {
    int[][] pairs = new int[position.length][2];
    for (int i = 0; i < position.length; i++) {
      pairs[i][0] = position[i];
      pairs[i][1] = speed[i];
    }

    // Arrays.sort(pairs, (a, b) -> b[0] - a[0]);
    Arrays.sort(pairs, (a, b) -> Integer.compare(b[0], a[0]));


    Stack<Double> stack = new Stack<>();
    for (int i = 0; i < pairs.length; i++) {
      Double time = (double) (target - pairs[i][0]) / pairs[i][1];
      stack.push(time);
      if (stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)) {
        stack.pop();
      }
    }

    return stack.size();
  }
}
