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
    public boolean hasCycle(ListNode head) {
        Set<ListNode> test = new HashSet<>();
        while(head != null){
            if(test.contains(head)){
                return true;
            }
            test.add(head);
            head = head.next;
        }
        return false;
    }
}
