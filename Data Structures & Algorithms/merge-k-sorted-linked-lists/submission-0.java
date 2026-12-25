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
    public ListNode mergeKLists(ListNode[] lists) {
       
    
        if(lists.length == 0){
            return null;
        }
        int gap = 1;


        while(gap < lists.length){
            for(int i = 0; i+ gap<lists.length; i = i+gap*2){
                lists[i] = mergeTwoLists(lists[i],lists[i+gap]);
            }
            gap = gap*2;
        }
        return lists[0];

    }
    
         public ListNode mergeTwoLists(ListNode l1, ListNode l2){
            ListNode Dummy = new ListNode(-1);
            ListNode tail = Dummy;

            ListNode temp1 = l1;
            ListNode temp2 = l2;

            while(temp1 != null && temp2 !=null){
                if(temp1.val <= temp2.val){
                    tail.next = temp1;
                    temp1 = temp1.next;
                }else{
                    tail.next = temp2;
                    temp2=temp2.next;
                }
                tail = tail.next;
            }
            if(temp1 == null){
                tail.next = temp2;
            }else{
                tail.next = temp1;
            }
return Dummy.next;
         }
}
