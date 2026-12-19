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
    public void reorderList(ListNode head) {
        List<ListNode> list = new ArrayList<>();

        // ListNode dummy = head;
        ListNode temp = head;

        while(temp != null) {
            list.add(temp);
            temp = temp.next;
        }

        int left = 0, right = list.size()-1;

        // List<Integer> result = new ArrayList<>();

        //   int left = 0;
        // int right = list.size() - 1;

        ListNode curr = head;

        while(left <= right) {

            if(left == right) {
                curr.next = list.get(left);
                curr = curr.next;
                break;
            }

            curr.next = list.get(left);
            curr = curr.next;

            curr.next = list.get(right);
            curr = curr.next;

            left++;
            right--;
        }

        curr.next = null;
    }
}
