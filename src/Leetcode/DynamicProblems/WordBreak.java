//problem - https://leetcode.com/problems/word-break/
//submission 1 - https://leetcode.com/submissions/detail/645925627/
//submission 2 - https://leetcode.com/submissions/detail/645924413/
package Leetcode.DynamicProblems;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean dp[] = new boolean[n];
        Set<String> set = new HashSet<String>();
        for (String word: wordDict)
            set.add(word);

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (i == 0) {
                    if (set.contains(s.substring(i, j + 1))) {
                        dp[j] = true;
                    }
                } else {
                    if (dp[i-1] && set.contains(s.substring(i, j + 1))) {
                        dp[j] = true;
                    }
                }
            }
        }
        return dp[n - 1];
    }
}
