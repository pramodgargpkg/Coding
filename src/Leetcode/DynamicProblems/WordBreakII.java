//problem - https://leetcode.com/problems/word-break-ii/
//submission - https://leetcode.com/submissions/detail/650027537/
//submission with Stringbuilder - https://leetcode.com/submissions/detail/650062127/
package Leetcode.DynamicProblems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreakII {
    List<String> ans;

    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<String>();
        for (String word : wordDict)
            set.add(word);
        ans = new ArrayList<>();
        backtrack(s, set, 0, new StringBuilder());
        return ans;
    }

    private void backtrack(String s, Set<String> set, int i, StringBuilder word) {
        if (i == s.length()) {
            ans.add(word.toString());
            return;
        }

        int j = i;
        while (j < s.length()) {
            int len = word.length();
            if (set.contains(s.substring(i, j + 1))) {
                if (word.length() == 0) {
                    backtrack(s, set, j + 1, word.append(s, i, j + 1));
                } else {
                    word.append(" ");
                    word.append(s, i, j + 1);
                    backtrack(s, set, j + 1, word);
                }
                word.setLength(len);
            }
            j++;
        }
    }
}
