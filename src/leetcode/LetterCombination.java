//problem - https://leetcode.com/explore/featured/card/april-leetcoding-challenge-2021/594/week-2-april-8th-april-14th/3701/
//submission - https://leetcode.com/submissions/detail/478082382/?from=explore&item_id=3701
package leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombination {

    public List<String> solution(String digits) {
        Map<Character, String> digitToCharacterMap = new HashMap<>();
        digitToCharacterMap.put('2', "abc");
        digitToCharacterMap.put('3', "def");
        digitToCharacterMap.put('4', "ghi");
        digitToCharacterMap.put('5', "jkl");
        digitToCharacterMap.put('6', "mno");
        digitToCharacterMap.put('7', "pqrs");
        digitToCharacterMap.put('8', "tuv");
        digitToCharacterMap.put('9', "wxyz");

        List<String> ans = new ArrayList<>();
        if (digits.length() == 0) return ans;
        ans.add("");
        for (int i = 0; i < digits.length(); i++) {
            String characterToAppend = digitToCharacterMap.get(digits.charAt(i));
            List<String> tempAns = new ArrayList<>();
            for (int j = 0; j < ans.size(); j++) {
                for (int k = 0; k < characterToAppend.length(); k++) {
                    String s = ans.get(j) + characterToAppend.charAt(k);
                    tempAns.add(s);
                }
            }
            ans.clear();
            ans.addAll(tempAns);
            tempAns.clear();

        }
        return ans;

    }
}
