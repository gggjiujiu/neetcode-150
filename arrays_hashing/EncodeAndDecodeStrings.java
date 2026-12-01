import java.util.ArrayList;
import java.util.List;


public class EncodeAndDecodeStrings {
  // Time complexity: O(m + n)
  // Space complexity: O(m + n)
  // m: the total length of all strings
  // n: the number of strings
  public String encode(List<String> strs) {
    StringBuilder encodedStrs = new StringBuilder();
    for (String str : strs) {
      encodedStrs.append(str.length()).append("#").append(str);
    }
    return encodedStrs.toString();
  }

  // Time complexity: O(m + n)
  // Space complexity: O(m + n)
  // m: the total length of all strings
  // n: the number of strings
  public List<String> decode(String str) {
    List<String> strs = new ArrayList<>();
    int i = 0;
    while (i < str.length()) {
      int j = i;
      while (str.charAt(j) != '#') j++;
      int strLen = Integer.parseInt(str.substring(i, j));
      i = j + strLen + 1;
      strs.add(str.substring(j + 1, i));
    }
    return strs;
  }

  public static void main(String[] args) {
    EncodeAndDecodeStrings eads = new EncodeAndDecodeStrings();
    List<String> strs = new ArrayList<>();
    strs.add("Hello");
    strs.add("World");
    String encodedStr = eads.encode(strs);
    System.out.println(encodedStr);
    System.out.println(eads.decode(encodedStr));
  }
}
