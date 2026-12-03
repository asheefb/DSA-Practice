package LeetCode.LinkedList.FastAndSlow;

/*
https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/
 */
public class RemoveNthNodeFromEndOfList {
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
