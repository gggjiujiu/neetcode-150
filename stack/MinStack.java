import java.util.Stack;

// One stack
// Time complexity: O(1) for all operations
// Space complexity: O(n)
class MinStack {
  long min;
  private final Stack<Long> stack = new Stack<>();

  public MinStack() {}

  public void push(int val) {
    if (stack.isEmpty()) {
      stack.push(0L);
      min = val;
    } else {
      stack.push(val - min);
      if (val < min)
        min = val;
    }
  }

  public void pop() {
    if (stack.isEmpty())
      return;
    long top = stack.pop();
    if (top < 0) {
      min = min - top;
    }
  }

  public int top() {
    long top = stack.peek();
    if (top < 0) {
      return (int) min;
    } else {
      return (int) (top + min);
    }
  }

  public int getMin() {
    return (int) min;
  }
}

// Two stacks
// Time complexity: O(1) for all operations
// Space complexity: O(n)
class MinStackTwoStack {
  private final Stack<Integer> stack = new Stack<>();
  private final Stack<Integer> minStack = new Stack<>();

  public MinStackTwoStack() {}

  public void push(int val) {
    stack.push(val);
    if (minStack.empty()) {
      minStack.push(val);
    } else if (val <= minStack.peek()) {
      minStack.push(val);
    }
  }

  public void pop() {
    if (stack.isEmpty())
      return;
    int top = stack.pop();
    if (top == minStack.peek()) {
      minStack.pop();
    }
  }

  public int top() {
    return stack.peek();
  }

  public int getMin() {
    return minStack.peek();
  }
}
