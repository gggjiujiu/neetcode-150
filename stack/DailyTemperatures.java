import java.util.Stack;

public class DailyTemperatures {
  // Time complexity: O(n)
  // Space complexity: O(n)
  public int[] dailyTemperatures(int[] temperatures) {
    Stack<Integer> descTemps = new Stack<>();
    descTemps.push(0);
    int[] result = new int[temperatures.length];
    result[temperatures.length - 1] = 0; // the last day
    for (int i = 1; i < temperatures.length; i++) {
      int currentTemp = temperatures[i];
      if (currentTemp <= temperatures[descTemps.peek()]) {
        descTemps.push(i);
        continue;
      }

      while (!descTemps.isEmpty() && currentTemp > temperatures[descTemps.peek()]) {
        int date = descTemps.pop();
        int waitingDays = i - date;
        result[date] = waitingDays;
      }

      descTemps.push(i);
    }

    return result;
  }
}
