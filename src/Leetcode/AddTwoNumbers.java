//problem - https://leetcode.com/problems/add-two-numbers/
//submission - https://leetcode.com/submissions/detail/610750239/
package Leetcode;

import Leetcode.LinkedListProblems.ListNode;

public class AddTwoNumbers {
    public ListNode solution(ListNode l1, ListNode l2) {
        ListNode sol = new ListNode();
        ListNode ans = sol;
        int carry = 0;
        while (l1 != null || l2 != null) {
            int sum = carry;
            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            sol.next = new ListNode(sum % 10);
            sol = sol.next;
            carry = sum / 10;
        }

        if (carry != 0) {
            sol.next = new ListNode(carry);
        }
        return ans.next;
    }
}
