//problem - https://leetcode.com/problems/majority-element/
//submission - https://leetcode.com/submissions/detail/635108175/
package Leetcode.ArrayProblems;

public class MajorityElement {
    public int majorityElement(int[] nums) {
        int ans = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (ans == nums[i]) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    count = 1;
                    ans = nums[i];
                }
            }
        }
        return ans;
    }
}
