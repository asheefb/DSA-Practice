package LeetCode.LinkedList.FastAndSlow;

/*
https://leetcode.com/problems/reorder-list/description/
 */
public class ReorderList {
    public void reorderList(ListNode head) {

        if (head == null || head.next == null)
            return;

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = slow;
        prev.next = null;

        secondHalf = reverse(secondHalf);

        merge(head, secondHalf);
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    private void merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);

        while (l1 != null && l2 != null) {
            dummy.next = l1;
            l1 = l1.next;
            dummy = dummy.next;
            dummy.next = l2;
            l2 = l2.next;
            dummy = dummy.next;
        }

        if (l1 != null)
            dummy.next = l1;

        if (l2 != null)
            dummy.next = l2;

    }
}
