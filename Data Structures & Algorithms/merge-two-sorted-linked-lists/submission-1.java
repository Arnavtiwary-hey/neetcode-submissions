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
          ListNode temp1 =list1;
        ListNode temp2 = list2;
        ListNode head = null;
     ListNode tail = null;

     if(temp1 == null){return temp2;}
      if(temp2 == null){return temp1;}
     

    while(temp1!=null && temp2!=null){
        if(temp1.val <= temp2.val){
            if(head == null){
                head = temp1;
                tail = temp1;
            }else{
                tail.next = temp1;
                tail = tail.next;
            }
            temp1 = temp1.next;
        }else{
             if(head == null){
                head = temp2;
                tail = temp2;
            }else{
                tail.next = temp2;
                tail = tail.next;
            }
            temp2 = temp2.next;
        }

    }
      if (temp1 == null) {
            tail.next = temp2;
        } else {
            tail.next = temp1;
        }

    return head;
    }
}