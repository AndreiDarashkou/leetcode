package medium;

//https://leetcode.com/problems/add-two-numbers/description/

import common.ListNode;

public class AddTwoNumbers {

    public static ListNode addTwoNumbers(ListNode h1, ListNode h2) {
        ListNode head = new ListNode();
        ListNode resultNode = head;
        boolean rest = false;
        while (h1 != null || h2 != null) {
            int val1 = h1 == null ? 0 : h1.val;
            int val2 = h2 == null ? 0 : h2.val;
            int val = val1 + val2;
            if (rest) {
                val += 1;
                rest = false;
            }
            if (val > 9) {
                resultNode.next = new ListNode(val - 10);
                rest = true;
            } else {
                resultNode.next = new ListNode(val);
            }
            resultNode = resultNode.next;
            h1 = h1 != null ? h1.next : null;
            h2 = h2 != null ? h2.next : null;
        }
        if (rest) {
            resultNode.next = new ListNode(1);
        }
        return head.next;
    }
}
