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
         ListNode x=head;
    ListNode y=null;
    while(x!=null){
        if(x.val==val){
           if(y==null){
            head=x.next;
           }else {
             y.next=x.next;
           }
        }else{
            y=x;
        }
        x=x.next;
    }
     return head;
}
}
