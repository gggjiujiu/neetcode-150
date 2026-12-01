import java.util.ArrayList;
import java.util.List;

public class EncodeAndDecodeStrings {
  public String encode(List<String> strs) {
    String encodedStr = "";
    for (String str : strs) {
      encodedStr = encodedStr + str.length() + "#" + str;
    }
    return encodedStr;
  }

  public List<String> decode(String str) {
    List<String> strs = new ArrayList<>();
    String strLen = "";
    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);
      if (c == '#') {
        int len = transferStrLenToNum(strLen);
        strs.add(str.substring(i + 1, i + len + 1));
        i = i + len;
        strLen = "";
      } else {
        strLen = strLen + c;
      }
    }

    return strs;
  }

  public int transferStrLenToNum(String strLen) {
    int len = 0;
    for (int i = 0; i < strLen.length(); i++) {
      char num = strLen.charAt(strLen.length() - 1 - i);
      len += (num - '0') * ((int) Math.pow(10, i));
    }
    return len;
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
