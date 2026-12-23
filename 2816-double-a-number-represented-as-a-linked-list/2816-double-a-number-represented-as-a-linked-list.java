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
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        ListNode forward;
        while(curr!=null){
            forward=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forward;
        }
        return prev;
    }
    public ListNode doubleIt(ListNode head) {
        ListNode temp=reverse(head);
        ListNode newHead=temp;
        int carry=0;
        ListNode newTail=temp;
        while(temp!=null){
            int product=temp.val*2+carry;
            temp.val=product%10;
            carry=product/10;
            newTail=temp;
            temp=temp.next;
        }
        if(carry>0){
            newTail.next=new ListNode(carry);
        }
        ListNode ans=reverse(newHead);
        return ans;
    }
}