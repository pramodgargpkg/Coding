package Leetcode.DynamicProblems;

public class DecodeWays {
    public int numDecodings(String s) {
        int curr = 0, curr_1, curr_2;
        curr_2 = 1;
        int i = s.length() - 1;
        if (s.charAt(i) == '0') {
            curr_1 = 0;
        } else {
            curr_1 = 1;
        }
        i--;
        curr = curr_1;
        while (i >= 0) {
            curr = 0;
            if (s.charAt(i) != '0') {
                curr += curr_1;
                if (Integer.parseInt(s.substring(i, i + 2)) <= 26) {
                    curr += curr_2;
                }
            }
            curr_2 = curr_1;
            curr_1 = curr;
            i--;
        }
        return curr;
    }
}
