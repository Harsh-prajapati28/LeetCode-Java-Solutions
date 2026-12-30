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
        int k=0;
        ListNode slow=head;
        ListNode fast=head;
        while(k<n){
            fast=fast.next;
            k++;
        }
        ListNode prev=null;
        while(fast!=null){
            prev=slow;
            fast=fast.next;
            slow=slow.next;
        }
        if(slow==head){
            head=head.next;
            return head;
        }
        prev.next=slow.next;
        return head;
    }
}