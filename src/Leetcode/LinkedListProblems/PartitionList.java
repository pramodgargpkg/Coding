//problem  - https://leetcode.com/problems/partition-list/
//submission - https://leetcode.com/submissions/detail/648683270/
package Leetcode.LinkedListProblems;

public class PartitionList {
    public ListNode partition(ListNode head, int x) {
        ListNode list1 = new ListNode();
        ListNode list2 = new ListNode();
        ListNode head1 = list1;
        ListNode head2 = list2;

        while (head != null) {
            if (head.val < x) {
                list1.next = new ListNode(head.val);
                list1 = list1.next;
            } else {
                list2.next = new ListNode(head.val);
                list2 = list2.next;
            }

            head = head.next;
        }
        head2 = head2.next;
        list1.next = head2;
        return head1.next;
    }
}
