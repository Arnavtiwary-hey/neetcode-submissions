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
//   int count = 0;
//         ListNode temp = head;

//         while(temp!=null){
//             count++;
//             temp = temp.next;
//         }
//         int pos = count -n;
//         temp = head;
//          if(pos == 0){
//             return head.next;
//         }
//         int i = 1;
//         while( i < pos){
//             temp = temp.next;
//             i++;
           
//         }
//         temp.next = temp.next.next;

       
//         return head;




        ListNode slow = head;
        ListNode fast = head;

        int i =0;
        while(i<n){
            fast = fast.next;
            i++;
        }
           if(fast == null){
            return slow.next;
           }
        while(fast.next!=null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return head;
    }
}
