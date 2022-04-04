//problem - https://leetcode.com/problems/number-of-longest-increasing-subsequence/
//submission https://leetcode.com/submissions/detail/645933024/
package Leetcode.DynamicProblems;

public class NumberOfLongestIncreasingSubsequence {
    public int findNumberOfLIS(int[] nums) {
        int len = nums.length, lengthOfLIS = 0, result = 0;
        int[] dp = new int[len]; // LIS length starting at `i`
        int[] count = new int[len];
        for (int i = len - 1; i >= 0; i--) {
            dp[i] = 1;
            count[i] = 1;
            for (int j = i + 1; j < len; j++) {
                if (nums[i] < nums[j]) {
                    if (dp[i] < (1 + dp[j])) {
                        dp[i] = 1 + dp[j];
                        count[i] = count[j];
                    } else if (dp[i] == (1 + dp[j])) {
                        count[i] += count[j];
                    }
                }
            }
            if (lengthOfLIS < dp[i]) {
                lengthOfLIS = dp[i];
                result = count[i];
            } else if (lengthOfLIS == dp[i]) {
                result += count[i];
            }
        }
        return result;
    }
}
