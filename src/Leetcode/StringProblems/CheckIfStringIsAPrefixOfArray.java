//problem - https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
//submission - https://leetcode.com/submissions/detail/637127681/
package Leetcode.StringProblems;

public class CheckIfStringIsAPrefixOfArray {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int j = 0;
        while (sb.length() < s.length() && j < words.length) {
            sb.append(words[j]);
            j++;
        }
        return sb.toString().equals(s);
    }
}
