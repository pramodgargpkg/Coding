//problem - https://leetcode.com/problems/permutation-sequence/
//submission - https://leetcode.com/submissions/detail/650747585/
package Leetcode.Backtracking;

import java.util.ArrayList;
import java.util.List;

public class PermutationSequence {

    public String getPermutation(int n, int k) {
        int[] factorial = new int[n];
        factorial[0] = 1;
        for (int i = 1; i < n; i++) {
            factorial[i] = factorial[i - 1] * i;
        }
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            nums.add(i);
        }
        StringBuilder sb = new StringBuilder();
        int i = 1;
        while (i <= n) {
            int temp = 0;
            int t = 0;
            while (temp + factorial[n - i] < k) {
                temp += factorial[n - i];
                t++;
            }
            sb.append(nums.remove(t));
            k -= temp;
            i++;
        }
        return sb.toString();
    }
}
