//problem - https://leetcode.com/problems/reorder-list/
//submission - https://leetcode.com/submissions/detail/648549862/
package Leetcode.LinkedListProblems;

public class ReorderList {
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (slow != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        //reverse linkedlist
        //reverse second half of list
        ListNode prev = null;
        ListNode curr = slow;
        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode result = new ListNode(-1);
        ListNode reverse = prev;
        boolean isEven = true;
        ListNode ptr = head;
        while (ptr != slow || reverse != null) {
            result.next = isEven ? ptr : reverse;
            ptr = isEven && ptr.next != null ? ptr.next : ptr;
            reverse = isEven && reverse.next != null ? reverse : reverse.next;
            isEven = !isEven;
            result = result.next;

        }
    }
}
