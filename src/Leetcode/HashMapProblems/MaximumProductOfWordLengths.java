package Leetcode.HashMapProblems;

public class MaximumProductOfWordLengths {
    public int maxProduct(String[] words) {
        int max = 0, n = words.length;
        int[] bits = new int[n];

        for (int i = 0; i < n; i++) {
            int num = 0;
            for (char ch : words[i].toCharArray()) {
                num |= 1 << (ch - 'a');
            }
            bits[i] = num;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((bits[i] & bits[j]) == 0) {
                    max = Math.max(max, words[i].length() * words[j].length());
                }
            }
        }

        return max;
    }
}
