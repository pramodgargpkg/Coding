package Leetcode.DynamicProblems;

import java.util.HashSet;

public class MaximumNumberOfRemovableCharacters {
    public int maximumRemovals(String s, String p, int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (condition(s, p, arr, mid)) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    public static boolean condition(String s, String p, int[] arr, int k) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i <= k; i++) {
            set.add(arr[i]);
        }
        int j = 0;
        for (int i = 0; i < s.length() && j < p.length(); i++) {
            if (!set.contains(i) && s.charAt(i) == p.charAt(j)) j++;
        }
        return j == p.length();
    }

}
