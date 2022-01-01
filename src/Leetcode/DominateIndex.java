//problem - https://leetcode.com/problems/largest-number-at-least-twice-of-others/
//submission - https://leetcode.com/submissions/detail/478197985/
package Leetcode;

public class DominateIndex {
    public int solution(int[] nums){
        int largest = nums[0];
        int index = 0;
        for (int i = 1; i < nums.length; i++) {
            largest = Integer.max(largest, nums[i]);
            if (largest == nums[i])
                index = i;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != largest && nums[i] * 2 > largest) {
                return -1;
            }
        }
        return index;
    }
}
