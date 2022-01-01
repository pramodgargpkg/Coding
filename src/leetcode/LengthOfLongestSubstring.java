//problem - https://leetcode.com/problems/longest-substring-without-repeating-characters/
//submission - https://leetcode.com/submissions/detail/610764781/
package leetcode;

import java.util.Arrays;
import java.util.HashMap;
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

    //submission - https://leetcode.com/submissions/detail/610776672/
    public int solution2(String s) {
        if (s.length() == 0) {
            return 0;
        }
        int ans = 0;
        HashMap<Character, Integer> index = new HashMap<>();
        int end = 0, start = 0;
        while (end < s.length()) {
            if (index.containsKey(s.charAt(end))) {
                ans = Math.max(ans, end - start);
                int duplicateIndex = index.get(s.charAt(end));
                for (int i = start; i <= duplicateIndex; i++) {
                    index.remove(s.charAt(i));
                }
                start = duplicateIndex + 1;
            }
            index.put(s.charAt(end), end);
            ans = Math.max(ans, end - start + 1);
            end++;
        }
        return ans;
    }

    //submission - https://leetcode.com/submissions/detail/610791333/
    public int solution3(String s) {
        int index[] = new int[128];
        if (s.length() == 0) {
            return 0;
        }
        Arrays.fill(index, -1);
        int ans = 0;
        int end = 0, start = 0, length = s.length();
        while (end < length) {
            if (index[s.charAt(end)] != -1) {
                ans = Math.max(ans, end - start);
                int duplicateIndex = index[s.charAt(end)];
                for (int i = start; i <= duplicateIndex; i++) {
                    index[s.charAt(i)] = -1;
                }
                start = duplicateIndex + 1;
            }
            index[s.charAt(end)] = end;
            ans = Math.max(ans, end - start + 1);
            end++;
        }
        return ans;
    }
}
