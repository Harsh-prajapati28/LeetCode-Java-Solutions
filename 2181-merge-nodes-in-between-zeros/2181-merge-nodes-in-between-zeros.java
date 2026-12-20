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
    public ListNode mergeNodes(ListNode head) {
        ListNode prev=head;
        ListNode curr=head.next;
        int sum=0;
        while(curr!=null){
            if(curr.val==0){
                curr.val=sum;
                prev.next=curr;
                prev=curr;
                sum=0;
            }
            else{
                sum+=curr.val;
            }
            curr=curr.next;
        }
        head=head.next;
        return head;
    }
}