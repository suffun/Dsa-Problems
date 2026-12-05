/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
         ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;

        while (true) {
            ListNode curr = prev;

            // Check if k nodes exist
            for (int i = 0; i < k && curr != null; i++) {
                curr = curr.next;
            }

            if (curr == null) break;

            ListNode groupEnd = curr;
            ListNode nextGroup = groupEnd.next;

            // Reverse k nodes
            ListNode p = nextGroup;
            curr = prev.next;

            while (curr != nextGroup) {
                ListNode next = curr.next;
                curr.next = p;
                p = curr;
                curr = next;
            }

            // Connect reversed group
            ListNode oldStart = prev.next;
            prev.next = groupEnd;
            prev = oldStart;
        }

        return dummy.next;
    }
}