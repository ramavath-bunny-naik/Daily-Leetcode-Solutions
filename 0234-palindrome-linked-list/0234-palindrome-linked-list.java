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
    public boolean isPalindrome(ListNode head) {
        Stack<Integer> st=new Stack<>();
         ListNode x=head;
        while(x!=null){
           st.push(x.val);
           x=x.next;
        }
        ListNode y=head;
        while(y!=null){
            if(y.val!=st.pop()){
                return false;
            }
            y=y.next;

        }
        return true;
        
    }
}