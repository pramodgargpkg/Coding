//problem - https://leetcode.com/problems/minimum-size-subarray-sum/
//submission - https://leetcode.com/submissions/detail/637285667/
package Leetcode.TwoPointerProblems;

public class MinimumSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int max = nums.length + 1;
        int j = 0, sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum >= target) {
                while (sum >= target && j <= i) {
                    max = Integer.min(max, i - j + 1);
                    sum -= nums[j];
                    j++;
                }
            }
        }
        return max == nums.length + 1 ? 0 : max;
    }
}
