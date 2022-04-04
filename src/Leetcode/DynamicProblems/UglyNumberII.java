//problem - https://leetcode.com/problems/ugly-number-ii/
//submission - https://leetcode.com/problems/ugly-number-ii/submissions/
package Leetcode.DynamicProblems;

public class UglyNumberII {
    public int nthUglyNumber(int n) {
        int dp[] = new int[n];
        int i = 0, j = 0, k = 0, l = 1;
        dp[0] = 1;
        while (l < n) {
            dp[l] = Math.min(dp[i] * 2, Math.min(dp[j] * 3, dp[k] * 5));
            if (dp[l] == dp[i] * 2) {
                i++;
            }
            if (dp[l] == dp[j] * 3) {
                j++;
            }
            if (dp[l] == dp[k] * 5) {
                k++;
            }
            l++;
        }
        return dp[n-1];
    }
}
