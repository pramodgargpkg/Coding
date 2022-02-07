//problem - https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
//submission - https://leetcode.com/submissions/detail/635891135/
//submission2 - https://leetcode.com/submissions/detail/635899971/
package Leetcode.LinkedListProblems;

public class RemoveDuplicatesFromSortedListII {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode ans = null;
        ListNode curr = head, prev = null;
        while (curr != null) {
            if (curr.next != null && curr.val == curr.next.val) {
                int temp = curr.val;
                while (curr != null && curr.val == temp) {
                    curr = curr.next;
                }
            } else {
                if (ans == null) {
                    prev = curr;
                    ans = curr;
                } else {
                    prev.next = curr;
                    prev = prev.next;
                }
//                 prev.next=null;
                curr = curr.next;
            }
        }
        if (prev != null) {
            prev.next = null;
        }
        return ans;
    }

    public ListNode deleteDuplicates2(ListNode head) {
        ListNode dummy = new ListNode(-1);
        ListNode prev = dummy;
        while (head != null) {
            if (head.next == null || head.val != head.next.val) {
                prev.next = head;
                head = head.next;
                prev = prev.next;
            } else {
                ListNode curr = head;
                while (curr != null && curr.val == head.val) {
                    curr = curr.next;
                }
                head = curr;
            }
        }
        prev.next = null;
        return dummy.next;
    }
}
