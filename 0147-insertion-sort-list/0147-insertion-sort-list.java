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
    public ListNode insertionSortList(ListNode head) {
        ListNode x=head.next;
        while(x!=null){
             ListNode y=head;
             while(y!=x&&y.val<=x.val){
                y=y.next;
             }
             while(y!=x){
                int temp=y.val;
                y.val=x.val;
                x.val=temp;

                y=y.next;
             }
            x=x.next;
        }
        return head;
    }
}