//problem - https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/
//submission - https://leetcode.com/submissions/detail/646917087/
package Leetcode.DynamicProblems;

public class MaximumLengthOfSubarrayWithPositiveProduct {
    public int getMaxLen(int[] nums) {
        int ans = 0, curr = 0, value = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                value = 1;
                curr = 0;
                continue;
            }
            int temp = nums[i] > 0 ? 1 : -1;
            value = value * temp;
            curr++;

            if (value > 0) {
                ans = Math.max(ans, curr);
            }
        }
        curr = 0;
        value = 1;
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i] == 0) {
                value = 1;
                curr = 0;
                continue;
            }
            int temp = nums[i] > 0 ? 1 : -1;
            value = value * temp;
            curr++;

            if (value > 0) {
                ans = Math.max(ans, curr);
            }
        }
        return ans;
    }
}
