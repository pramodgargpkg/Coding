//problem - https://leetcode.com/problems/zigzag-conversion/
//solution - https://leetcode.com/submissions/detail/610926180/
package Leetcode;

public class ZigzagConversion {
    public String solution(String s, int numRows) {
        char[] ch = s.toCharArray();
        StringBuilder[] sb = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            sb[i] = new StringBuilder();
        }
        int i = 0;
        while (i < s.length()) {
            for (int j = 0; j < numRows && i < s.length(); j++) {
                sb[j].append(ch[i++]);
            }

            for (int j = numRows - 2; j > 0 && i < s.length(); j--) {
                sb[j].append(ch[i++]);
            }
        }
        StringBuilder ans = new StringBuilder();
        for (StringBuilder sw : sb) ans.append(sw);
        return ans.toString();
    }
}
