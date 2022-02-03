//problem - https://leetcode.com/problems/second-largest-digit-in-a-string/submissions/
//submission - https://leetcode.com/submissions/detail/633554893/

package Leetcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SecondLargestDigitInAString {
    public int secondHighest(String s) {
        Set<Integer> uniqueNums = new HashSet<>();
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)>='0' && s.charAt(i)<='9'){
                uniqueNums.add((int)s.charAt(i)-'0');
            }
        }
        List<Integer> sortedNums = new ArrayList<>(uniqueNums);
        Collections.sort(sortedNums);
        return sortedNums.size()<2?-1:sortedNums.get(sortedNums.size()-2);
    }
}
