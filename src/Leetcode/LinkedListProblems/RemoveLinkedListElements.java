//problem - https://leetcode.com/problems/remove-linked-list-elements/
//submission - https://leetcode.com/submissions/detail/649273974/
package Leetcode.LinkedListProblems;

public class RemoveLinkedListElements {
    public ListNode removeElements(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }
        ListNode curr = head;
        while (curr != null) {
            if (curr.next != null && curr.next.val == val) {
                ListNode next = curr.next;
                curr.next = next.next;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }
}
