//problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
//submission - https://leetcode.com/submissions/detail/646921678/
package Leetcode.DynamicProblems;

public class BestTimeToBuyAndSellStock {
    public int maxProfit(int[] prices) {
        int minvalue = prices[0];
        int ans = 0;
        for (int i = 1; i < prices.length; i++) {
            minvalue = Math.min(minvalue, prices[i]);
            ans = Math.max(ans, prices[i] - minvalue);
        }
        return ans;
    }
}
