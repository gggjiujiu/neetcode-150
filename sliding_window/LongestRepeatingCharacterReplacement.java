import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingCharacterReplacement {
  // Time complexity: O(n), where n is the length of s.
  // Space complexity: O(m), where m is the number of distinct characters in s.
  // Since m <= 26, the space complexity is O(1) for this problem.
  public int characterReplacement(String s, int k) {
    Map<Character, Integer> freqByChar = new HashMap<>();
    int maxFreq = 0;
    int l = 0;
    int maxLen = 0;
    for (int r = 0; r < s.length(); r++) {
      char c = s.charAt(r);
      int freq = freqByChar.getOrDefault(c, 0) + 1;
      freqByChar.put(c, freq);
      maxFreq = Math.max(maxFreq, freq);
      while (((r - l + 1) - maxFreq) > k) {
        char removedChar = s.charAt(l);
        freqByChar.put(removedChar, freqByChar.get(removedChar) - 1);
        l++;
      }

      maxLen = Math.max(maxLen, r - l + 1);
    }

    return maxLen;
  }
}
