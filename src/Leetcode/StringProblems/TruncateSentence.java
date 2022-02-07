//problem - https://leetcode.com/problems/truncate-sentence/
//submission - https://leetcode.com/submissions/detail/636589099/

package Leetcode.StringProblems;

public class TruncateSentence {
    public String truncateSentence(String s, int k) {
        String[] s2 = s.split(" ");
        if (k == 0) {
            return "";
        }
        String ans = s2[0];
        for (int i = 1; i < k; i++) {
            ans += " " + s2[i];
        }
        return ans;
    }
}
