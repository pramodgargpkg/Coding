//problem - https://leetcode.com/problems/backspace-string-compare/
//submission - https://leetcode.com/submissions/detail/636298086/
package Leetcode.StringProblems;

public class BackspaceStringCompare {
    public boolean backspaceCompare(String s, String t) {
        s = modifiedString(s);
        t = modifiedString(t);
        if (s.equals(t)) {
            return true;
        }
        return false;
    }

    private String modifiedString(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '#') {
                if (sb.length()>0)
                    sb.deleteCharAt(sb.length() - 1);
            } else {
                sb.append(s.charAt(i));
            }
            i++;
        }
        return sb.toString();
    }
}
