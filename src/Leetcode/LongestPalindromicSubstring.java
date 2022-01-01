//problem - https://leetcode.com/problems/longest-palindromic-substring/
//submission - https://leetcode.com/submissions/detail/610849257/
package Leetcode;

import java.util.Arrays;

public class LongestPalindromicSubstring {
    //submission1 - https://leetcode.com/submissions/detail/610849257/
    //submission2 - https://leetcode.com/submissions/detail/610850892/
    public String solution1(String s) {
        if (s.length() <= 1) {
            return s;
        }
        boolean dp[][] = new boolean[s.length()][s.length()];
        int maxLen = 1, begin = 0;
        for (int i = 0; i < s.length(); i++) {
            dp[i][i] = true;
        }
        for (int length = 2; length <= s.length(); length++) {
            for (int start = 0; start < s.length() - length + 1; start++) {
                int end = start + length - 1;
                if (length == 2) {
                    if (s.charAt(start) == s.charAt(end)) {
                        dp[start][end] = true;
                        maxLen = 2;
                        begin = start;
                    }
                } else {
                    if (s.charAt(start) == s.charAt(end) && dp[start + 1][end - 1]) {
                        dp[start][end] = true;
                        if (length > maxLen) {
                            maxLen = length;
                            begin = start;
                        }
                    } else {
                        dp[start][end] = false;
                    }
                }
            }
        }
        return s.substring(begin, begin + maxLen);
    }

    //submission3 - https://leetcode.com/submissions/detail/610854565/
    public String solution2(String s) {
        String ans = "";
        int maxLen = 0;
        for (int i = 0; i < s.length(); i++) {
            int left = i, right = i;
            while (left >= 0 & right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (maxLen < right - left + 1) {
                    maxLen = right - left + 1;
                    ans = s.substring(left, right + 1);
                }
                left--;
                right++;
            }
            left = i;
            right = i + 1;
            while (left >= 0 & right < s.length() && s.charAt(left) == s.charAt(right)) {
                if (maxLen < right - left + 1) {
                    maxLen = right - left + 1;
                    ans = s.substring(left, right + 1);
                }
                left--;
                right++;
            }
        }
        return ans;
    }


}
