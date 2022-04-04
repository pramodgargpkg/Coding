//problem - https://leetcode.com/problems/permutations-ii/
//submission - https://leetcode.com/submissions/detail/648103097/
package Leetcode.Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PermutationsII {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        Arrays.sort(nums);
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> list = new ArrayList<>();

        backtrack(nums, map, new ArrayList<Integer>(), list);
        return list;
    }

    private void backtrack(int[] nums, Map<Integer, Integer> map, ArrayList<Integer> currList, List<List<Integer>> list) {
        if (currList.size() == nums.length) {
            list.add(new ArrayList<>(currList));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) <= 0) {
                continue;
            }

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            currList.add(nums[i]);
            map.put(nums[i], map.get(nums[i]) - 1);

            backtrack(nums, map, currList, list);

            currList.remove(currList.size()-1);
            map.put(nums[i], map.get(nums[i]) + 1);
        }
    }
}
