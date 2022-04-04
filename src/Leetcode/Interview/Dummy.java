package Leetcode.Interview;

import java.util.Arrays;

public class Dummy {
    public int solution(int[] A) {
        // write your code in Java SE 8
        Arrays.sort(A);
        int ans = 1;
        for (int i = 0; i < A.length; i++) {
            if (A[i] <= 0) {
                continue;
            }
            int j = i;
            if (A[i] == ans) {
                while (j<A.length && A[j] == A[i]) {
                    j++;
                }
                i = j - 1;
                ans++;
            } else {
                break;
            }
        }
        return ans;
    }
}
