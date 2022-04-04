//problem - https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/
//submission - https://leetcode.com/submissions/detail/649296406/
//submission TLE - https://leetcode.com/submissions/detail/649292954/
package Leetcode.DynamicProblems;

import java.util.HashMap;
import java.util.Map;

public class LongestArithmeticSubsequenceOfGivenDifference {
    public int longestSubsequence(int[] arr, int difference) {
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 1;
        for (int i = 0; i < arr.length; i++) {
            int temp = map.getOrDefault(arr[i] - difference, 0) + 1;
            map.put(arr[i], temp);
            ans = Math.max(ans, map.get(arr[i]));
        }
        return ans;
    }
}
