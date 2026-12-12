public class BestTimeToBuyAndSellStock {
  // Time complexity: O(n)
  // Space complexity: O(1)
  public int maxProfit(int[] prices) {
    int maxProfit = 0;
    int minBuyingPrice = prices[0];

    for (int i = 1; i < prices.length; i++) {
      int profit = prices[i] - minBuyingPrice;
      if (profit > maxProfit)
        maxProfit = profit;
      if (minBuyingPrice > prices[i])
        minBuyingPrice = prices[i];
    }

    return maxProfit;
  }
}
