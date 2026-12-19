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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode curr = head;
        int index = 0;
        int count = 0;

        while(curr != null){
            curr = curr.next;
            count++;
        }
        curr = head;

        if(count == n){
            return head.next;
        }

        ListNode prev = null;

        while(index < count-n){
            prev = curr;
            curr = curr.next;
            index++;
        }
        prev.next = curr.next;
        curr.next = null;

        return head;

    }
}
