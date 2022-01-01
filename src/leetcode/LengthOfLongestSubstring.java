//problem - https://leetcode.com/problems/longest-substring-without-repeating-characters/
//submission - https://leetcode.com/submissions/detail/610764781/
package leetcode;

import java.util.LinkedList;
import java.util.Queue;

public class LengthOfLongestSubstring {
    public int solution(String s) {
        Queue<Character> queue = new LinkedList<>();
        if (s.length() < 2) {
            return s.length();
        }
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!queue.isEmpty() && queue.contains(s.charAt(i))) {
                while (queue.peek() != s.charAt(i)) {
                    queue.remove();
                }
                queue.remove();
            }
            queue.add(s.charAt(i));
            ans = Integer.max(ans, queue.size());
        }

        return ans;
    }
}
