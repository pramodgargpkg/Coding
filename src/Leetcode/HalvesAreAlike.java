//problem - https://leetcode.com/explore/featured/card/april-leetcoding-challenge-2021/593/week-1-april-1st-april-7th/3699/
//submission -  https://leetcode.com/submissions/detail/477713436/?from=explore&item_id=3699
package Leetcode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class HalvesAreAlike {
    public boolean solution(String s) {
        int length = s.length();
        return calucalateVowels(s.substring(0, length / 2)) == calucalateVowels(s.substring(length / 2));

    }

    public int calucalateVowels(String s) {
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'));
        int noOfVowels = 0;
        for (int i = 0; i < s.length(); i++) {
            if (vowels.contains(s.charAt(i))) {
                noOfVowels++;
            }
        }
        return noOfVowels;
    }
}
