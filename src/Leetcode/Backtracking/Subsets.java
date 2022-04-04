package Leetcode.Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        Set<List<Integer>> subset = new HashSet<>();
        Arrays.sort(nums);
        subsetUtils(nums, nums.length, 0, new ArrayList<>(), subset);
        List<List<Integer>> ans = new ArrayList<>();
        ans.addAll(subset);
        return ans;
    }

    private void subsetUtils(int[] nums, int length, int i, ArrayList<Integer> o, Set<List<Integer>> ans) {
        if (i == length) {
            ans.add(o);
            return;
        }

        subsetUtils(nums, length, i + 1, new ArrayList<>(o), ans);
        o.add(nums[i]);
        subsetUtils(nums, length, i + 1, new ArrayList<>(o), ans);
    }

    public List<List<Integer>> subsets2(int[] nums) {
        int n = nums.length;
        int sets = 1 << n;
        Arrays.sort(nums);
        Set<List<Integer>> subsets = new HashSet<>();

        for (int i = 0; i < sets; i++) {
            List<Integer> temp = new ArrayList<>();
            int k = i;
            int c = 0;
            while (k > 0) {
                if ((k & 1) > 0) {
                    temp.add(nums[c]);
                }
                k = k >> 1;
                c++;
            }
            subsets.add(temp);
        }
        return subsets.stream().collect(Collectors.toList());
    }
}
