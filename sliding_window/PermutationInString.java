public class PermutationInString {
  // Time complexity: O(n), where n is s2.length().
  // Space complexity: O(1).
  public boolean checkInclusion(String s1, String s2) {
    if (s1.length() > s2.length())
      return false;

    int[] s1Count = new int[26];
    int[] s2Count = new int[26];

    for (int i = 0; i < s1.length(); i++) {
      s1Count[s1.charAt(i) - 'a']++;
      s2Count[s2.charAt(i) - 'a']++;
    }

    int matches = 0;
    for (int i = 0; i < 26; i++) {
      if (s1Count[i] == s2Count[i])
        matches++;
    }

    int l = 0;
    for (int r = s1.length(); r < s2.length(); r++) {
      if (matches == 26)
        return true;

      int idx = s2.charAt(r) - 'a';
      s2Count[idx]++;
      if (s1Count[idx] == s2Count[idx]) {
        matches++;
      } else if (s1Count[idx] == s2Count[idx] - 1) {
        matches--;
      }

      idx = s2.charAt(l) - 'a';
      s2Count[idx]--;
      if (s1Count[idx] == s2Count[idx]) {
        matches++;
      } else if (s1Count[idx] == s2Count[idx] + 1) {
        matches--;
      }

      l++;
    }

    if (matches == 26)
      return true;
    else
      return false;
  }

  // Time complexity: O(n * m), where n is s2.length() and m is s1.length().
  // Space complexity: O(1).
  public boolean checkInclusionByRecountingWindows(String s1, String s2) {
    int s1Len = s1.length();
    int s2Len = s2.length();

    if (s1Len > s2Len)
      return false;

    int[] countS1 = new int[26];
    for (int i = 0; i < s1Len; i++) {
      int idx = s1.charAt(i) - 'a';
      countS1[idx]++;
    }

    for (int i = 0; i < s2Len - s1Len + 1; i++) {
      if (countS1[s2.charAt(i) - 'a'] == 0) {
        continue;
      }

      int[] countS2 = new int[26];
      for (int k = i; k < i + s1Len; k++) {
        int idx = s2.charAt(k) - 'a';
        countS2[idx]++;
      }

      int flag = 0;
      for (int j = 0; j < 26; j++) {
        if (countS1[j] != countS2[j]) {
          flag = 1;
          break;
        }
      }
      if (flag == 0)
        return true;
    }

    return false;
  }
}
