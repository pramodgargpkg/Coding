package Leetcode.Interview;

public class SmallestNonNegativeNumber {
    public int solution(int N) {
        // write your code in Java SE 8
        return (int) ((N % 9 + 1) * Math.pow(10, (N / 9)) - 1);
    }
}
