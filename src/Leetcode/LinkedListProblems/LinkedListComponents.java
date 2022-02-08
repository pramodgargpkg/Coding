//problem - https://leetcode.com/problems/linked-list-components/
//submission - https://leetcode.com/submissions/detail/637111357/
package Leetcode.LinkedListProblems;

import java.util.HashSet;
import java.util.Set;

public class LinkedListComponents {
    public int numComponents(ListNode head, int[] nums) {
        int count = 0;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        while (head != null) {
            if (set.contains(head.val)) {
                count++;
                while (head != null && set.contains(head.val)) {
                    head = head.next;
                }
            } else {
                head = head.next;
            }
        }
        return count;
    }
}
