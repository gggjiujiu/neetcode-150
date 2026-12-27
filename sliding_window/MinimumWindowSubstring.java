import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {
  // Time complexity: O(n), where n is the length of s and m is the length of t.
  // If m > n, we return immediately. Otherwise, building countT takes O(m),
  // and left and right each move at most n times, so O(m + 2n) = O(n).
  // Space complexity: O(k), where k is the number of distinct characters across s and t.
  public String minWindow(String s, String t) {
    if (s.length() < t.length())
      return "";

    Map<Character, Integer> countT = new HashMap<>();
    for (int i = 0; i < t.length(); i++) {
      char c = t.charAt(i);
      countT.put(c, countT.getOrDefault(c, 0) + 1);
    }

    int[] result = {-1, -1};
    int minimumRes = Integer.MAX_VALUE;
    int left = 0;
    int right = 0;
    int have = 0;
    int need = countT.size();
    Map<Character, Integer> countS = new HashMap<>();
    while (right < s.length()) {
      char rightChar = s.charAt(right);
      countS.put(rightChar, countS.getOrDefault(rightChar, 0) + 1);
      if (countT.containsKey(rightChar)
              && countT.get(rightChar).equals(countS.get(rightChar)))
        have++;
      while (have == need) {
        int len = right - left + 1;
        if (minimumRes > len) {
          minimumRes = len;
          result[0] = left;
          result[1] = right;
        }
        char leftChar = s.charAt(left);
        countS.put(leftChar, countS.get(leftChar) - 1);
        if (countT.containsKey(leftChar) && countT.get(leftChar) > countS.get(leftChar))
          have--;
        left++;
      }
      right++;
    }

    if (result[0] == -1)
      return "";
    return s.substring(result[0], result[1] + 1);
  }
}
