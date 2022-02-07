//problem - https://leetcode.com/problems/n-th-tribonacci-number/
//submission - https://leetcode.com/submissions/detail/636580229/
package Leetcode.DynamicProblems;

public class NthTribonacciNumber {

    public int tribonacci(int n) {
        int T0 = 0, T1 = 1, T2 = 1;
        if (n == 0) {
            return T0;
        }

        if (n == 1) {
            return T1;
        }

        if (n == 2) {
            return T2;
        }
        int curr = T2;
        for (int i = 3; i <= n; i++) {
            curr = T0 + T1 + T2;
            T0 = T1;
            T1 = T2;
            T2 = curr;
        }
        return curr;
    }
}
