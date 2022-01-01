//problem - https://leetcode.com/problems/two-sum/
//solution - https://leetcode.com/submissions/detail/610728267/
package Leetcode;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        int sol[] = new int[2];
        Map<Integer, Integer> index = new HashMap<>();
        index.put(nums[0], 0);
        for (int i = 1; i < nums.length; i++) {
            if (index.containsKey(target - nums[i])) {
                sol[0] = index.get(target - nums[i]);
                sol[1] = i;
                break;
            }
            index.put(nums[i], i);
        }
        return sol;
    }
}
