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
    public ListNode removeElements(ListNode head, int val) {
       while (head != null && head.val == val) {
            head = head.next;
        }

        // Step 2: Traverse the remaining list
        ListNode temp = head;

        while (temp != null && temp.next != null) {

            if (temp.next.val == val) {
                // Delete and stay
                temp.next = temp.next.next;
            } else {
                // Keep and move
                temp = temp.next;
            }
        }

        return head; 
    }
}