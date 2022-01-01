//problem - https://leetcode.com/explore/challenge/card/april-leetcoding-challenge-2021/594/week-2-april-8th-april-14th/3702/
//submission - https://leetcode.com/submissions/detail/478454930/?from=explore&item_id=3702
package Leetcode;

import java.util.Arrays;
import java.util.Comparator;

public class VerifyingAnAlienDictionary {
    public boolean solution(String[] words, String order) {
        String sortedWords[] = words.clone();
        Arrays.sort(sortedWords, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int pos1 = 0;
                int pos2 = 0;
                for (int i = 0; i < Math.min(o1.length(), o2.length()) && pos1 == pos2; i++) {
                    pos1 = order.indexOf(o1.charAt(i));
                    pos2 = order.indexOf(o2.charAt(i));
                }

                if (pos1 == pos2 && o1.length() != o2.length()) {
                    return o1.length() - o2.length();
                }

                return pos1 - pos2;
            }
        });

        for (int i = 0; i < words.length; i++) {
            if (words[i] != sortedWords[i]) {
                return false;
            }
        }
        return true;
    }
}
