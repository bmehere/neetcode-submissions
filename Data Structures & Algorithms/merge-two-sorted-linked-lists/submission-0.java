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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode result = null;
        ListNode resCurr = result;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                if(resCurr == null){
                    resCurr = new ListNode(list1.val, null);
                    result = resCurr;
                    list1 = list1.next;
                }else{
                    resCurr.next = new ListNode(list1.val, null);
                    resCurr = resCurr.next;
                    list1 = list1.next;

                }
            }else{
                if(resCurr == null){
                    resCurr = new ListNode(list2.val, null);
                    result = resCurr;
                    list2 = list2.next;
                }else{
                    resCurr.next = new ListNode(list2.val, null);
                    resCurr = resCurr.next;
                    list2 = list2.next;
                }
            }
        }

        while(list1 != null){
            if(resCurr == null){
                    resCurr = new ListNode(list1.val, null);
                    result = resCurr;
                    list1 = list1.next;
                }else{
                    resCurr.next = new ListNode(list1.val, null);
                    resCurr = resCurr.next;
                    list1 = list1.next;

                }

        }

        while(list2 != null){
        
        if(resCurr == null){
                    resCurr = new ListNode(list2.val, null);
                    result = resCurr;
                    list2 = list2.next;
                }else{
                    resCurr.next = new ListNode(list2.val, null);
                    resCurr = resCurr.next;
                    list2 = list2.next;

        }
        }
        
        return result;
    }
}