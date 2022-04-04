package Leetcode;

public class CountGoodNumbers {
    public int countGoodNumbers(long n) {
        long modulo = 1000000007;
        if (n < 1) {
            return 0;
        }
        long ans = 5;
        int evenIndex = 5;
        int oddIndex = 4;
        for (long i = 2; i <= n; i++) {
            if (i % 2 == 1) {
                //even index
                ans = (((ans % modulo) * (evenIndex % modulo)) % modulo);
            } else {
                //odd index
                ans = (((ans % modulo) * (oddIndex % modulo)) % modulo);
            }
        }
        return (int) ans;

    }
}
