//problem - https://leetcode.com/problems/reverse-nodes-in-k-group/
//submission - https://leetcode.com/submissions/detail/648494371/
package Leetcode.LinkedListProblems;

public class ReverseNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null) {
            return null;
        }

        ListNode curr = head;
        ListNode prev = null;
        ListNode next = null;
        int count = 0;
        while (k > count && curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            count++;
        }
        head.next = reverseKGroup(next, k);
        return prev;
    }
}
