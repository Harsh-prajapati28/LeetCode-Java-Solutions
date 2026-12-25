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
    public ListNode reverse(ListNode head,int left,int right){
        ListNode prev=null;
        ListNode curr=head;
        ListNode forward;
        int i=left;
        while(curr!=null && i<=right){
            forward=curr.next;
            curr.next=prev;
            prev=curr;
            curr=forward;
            i++;
        }
        return prev;
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp=head;
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode prev=dummy;
        int i=1;
        while(temp!=null && i<left){
            prev=temp;
            temp=temp.next;
            i++;
        }
        ListNode forward=temp;
        while(forward!=null && i<=right){
            forward=forward.next;
            i++;
        }
        ListNode reversedHead=reverse(temp,left,right);
        prev.next=reversedHead;
        temp.next=forward;
        return dummy.next;
    }
}