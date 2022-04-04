//problem - https://leetcode.com/problems/last-moment-before-all-ants-fall-out-of-a-plank/
//submission - https://leetcode.com/submissions/detail/665184075/
package Leetcode.Misc;

public class LastMomentBeforeAllAntsFallOutOfAPlank {
    public int getLastMoment(int n, int[] left, int[] right) {
        int ans = 0;
        for (int i = 0; i < left.length; i++) {
            ans = Math.max(ans, left[i]);
        }

        for (int i = 0; i < right.length; i++) {
            ans = Math.max(ans, Math.abs(n - right[i]));
        }

        return ans;
    }
}
