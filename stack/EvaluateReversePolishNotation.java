import java.util.Stack;

public class EvaluateReversePolishNotation {
  // Time complexity: O(n)
  // Space complexity: O(n)
  public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();
    for (String token : tokens) {
      switch (token) {
        case "+":
          stack.push(stack.pop() + stack.pop());
          break;
        case "-": {
          int num1 = stack.pop();
          int num2 = stack.pop();
          stack.push(num2 - num1);
          break;
        }
        case "*":
          stack.push(stack.pop() * stack.pop());
          break;
        case "/": {
          int num1 = stack.pop();
          int num2 = stack.pop();
          stack.push(num2 / num1);
          break;
        }
        default:
          stack.push(Integer.parseInt(token));
      }
    }

    return stack.pop();
  }
}
