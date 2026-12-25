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
    public ListNode removeNodes(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode reversedHead=reverse(head);
        int maxVal=reversedHead.val;
        ListNode temp=reversedHead.next;
        ListNode prev=reversedHead;
        while(temp!=null){
            if(temp.val >= maxVal){
                maxVal=temp.val;
                prev=temp;
            }
            else{
                prev.next=temp.next;
            }   
            temp=temp.next;
        }
        ListNode newHead=reverse(reversedHead);
        return newHead;
    }
}