//problem - https://leetcode.com/problems/is-subsequence/
//submission - https://leetcode.com/submissions/detail/649066508/
package Leetcode.DynamicProblems;

public class IsSubsequence {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}
