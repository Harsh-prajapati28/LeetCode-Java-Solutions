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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null){
            return null;
        }
        ListNode tail=head;
        int size=1;
        while(tail.next!=null){
            tail=tail.next;
            size++;
        }
        tail.next=head;
        k=k%size;
        int n=0;
        ListNode curr=head;
        while(n<size-k-1){
            n++;
            curr=curr.next;
        }
         head=curr.next;
        curr.next=null;
        return head;
    }
}