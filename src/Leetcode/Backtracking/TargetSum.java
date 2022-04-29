//problem - https://leetcode.com/problems/target-sum/
//submission - https://leetcode.com/submissions/detail/673842996/
package Leetcode.Backtracking;

public class TargetSum {
    int ans;

    public int findTargetSumWays(int[] nums, int target) {
        ans = 0;
        findTargetSumWaysHelper(nums, target, 0, 0);
        return ans;
    }

    private void findTargetSumWaysHelper(int[] nums, int target, int i, int currSum) {
        if (currSum == target && i == nums.length ) {
            ans++;
        }

        if (i == nums.length) {
            return;
        }

        findTargetSumWaysHelper(nums, target, i + 1, currSum + nums[i]);
        findTargetSumWaysHelper(nums, target, i + 1, currSum - nums[i]);
    }
}
