public class ValidPalindrome {
  // Time complexity: O(n)
  // Space complexity: O(n)
  public boolean isPalindromeUsingReverse(String s) {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (Character.isLetterOrDigit(c)) {
        sb.append(Character.toLowerCase(c));
      }
    }

    return sb.toString().equals(sb.reverse().toString());
  }

  // Two pointers
  // Time complexity: O(n)
  // Space complexity: O(1)
  public boolean isPalindrome(String s) {
    // 0123
    // abba
    int startIdx = 0;
    int endIdx = s.length() - 1;
    while (startIdx < endIdx) {
      char startChar = s.charAt(startIdx);
      char endChar = s.charAt(endIdx);
      if (isAlphanumeric(startChar) && isAlphanumeric(endChar)) {
        if (Character.toLowerCase(startChar) == Character.toLowerCase(endChar)) {
          startIdx++;
          endIdx--;
          continue;
        } else {
          return false;
        }
      }

      if (!isAlphanumeric(startChar) && !isAlphanumeric(endChar)) {
        startIdx++;
        endIdx--;
      } else if (!isAlphanumeric(startChar)) {
        startIdx++;
      } else {
        endIdx--;
      }
    }

    return true;
  }

  public boolean isAlphanumeric(char c) {
    if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
      return true;
    }
    return false;
  }
}
