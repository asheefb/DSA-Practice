package LeetCode.LinkedList.FastAndSlow;

/*
https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/
 */
public class RemoveNthNodeFromEndOfList {

    //using 2 pointers
    public ListNode removeNthFromEnd2(ListNode head, int n) {
        if (head == null)
            return null;

        ListNode slow = head;
        ListNode fast = head;

        int count = 1;

        while (count <= n) {
            fast = fast.next;
            count++;
        }

        if (fast == null)
            return head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        slow.next = slow.next.next;

        return head;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null)
            return null;
        int size = 0;

        ListNode temp = head;

        while (temp != null) {
            temp = temp.next;
            size++;
        }

        if (n > size)
            return head;
        else if (n == size)
            return head.next;

        int count = size - n;

        ListNode temp2 = head;
        while (count - 1 != 0) {
            temp2 = temp2.next;
            count--;
        }

        temp2.next = temp2.next.next;

        return head;
    }
}
