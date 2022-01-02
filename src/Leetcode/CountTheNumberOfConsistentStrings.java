//problem - https://leetcode.com/problems/count-the-number-of-consistent-strings/
//submission - https://leetcode.com/submissions/detail/611422321/

package Leetcode;

import java.util.Arrays;

public class CountTheNumberOfConsistentStrings {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean allowedCharacters[] = new boolean[26];
        Arrays.fill(allowedCharacters, false);
        for (int i = 0; i < allowed.length(); i++) {
            allowedCharacters[allowed.charAt(i) - 97] = true;
        }
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            int flag = 1;
            for (int j = 0; j < words[i].length(); j++) {
                if (!allowedCharacters[words[i].charAt(j)-97]) {
                    flag = 0;
                    break;
                }
            }
            count += flag;
        }
        return count;
    }
}
