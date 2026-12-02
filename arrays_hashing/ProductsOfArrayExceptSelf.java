public class ProductsOfArrayExceptSelf {

  public int[] productExceptSelfWithoutExtraArrays(int[] nums) {
    int numsLength = nums.length;
    int[] result = new int[numsLength];

    result[0] = 1;
    for (int i = 1; i < numsLength; i++) {
      result[i] = nums[i - 1] * result[i - 1];
    }

    int suffix = 1;
    for (int i = numsLength - 1; i >= 0; i--) {
      result[i] *= suffix;
      suffix *= nums[i];
    }

    return result;
  }

  public int[] productExceptSelf(int[] nums) {
    int numsLength = nums.length;
    int[] prefixAry = new int[numsLength];
    int[] suffixAry = new int[numsLength];

    int prefix = 1;
    prefixAry[0] = prefix;
    int suffix = 1;
    suffixAry[numsLength - 1] = suffix;
    for (int i = 1; i < numsLength; i++) {
      prefix *= nums[i - 1];
      prefixAry[i] = prefix;
      suffix *= nums[numsLength - i];
      suffixAry[numsLength - 1 - i] = suffix;
    }

    int[] result = new int[numsLength];
    for (int i = 0; i < numsLength; i++) {
      result[i] = prefixAry[i] * suffixAry[i];
    }

    return result;
  }

}
