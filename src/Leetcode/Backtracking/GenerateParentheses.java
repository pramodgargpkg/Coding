//problem - https://leetcode.com/problems/generate-parentheses/
//submission - https://leetcode.com/submissions/detail/635222478/
package Leetcode.Backtracking;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    List<String> list;

    public List<String> generateParenthesis(int n) {
        list = new ArrayList<>();
        generateParenthesisUtil(n - 1, n, "(");
        return list;
    }

    private void generateParenthesisUtil(int open, int close, String s) {
        if (open == 0 && close == 0) {
            list.add(s);
            return;
        }

        if (open > 0) generateParenthesisUtil(open - 1, close, s + "(");
        if (close > 0 && close > open) generateParenthesisUtil(open, close - 1, s + ")");
    }
}
