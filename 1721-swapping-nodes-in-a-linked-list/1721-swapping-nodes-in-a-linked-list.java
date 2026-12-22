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
    public ListNode swapNodes(ListNode head, int k) {
        int n=1;
        ListNode curr=head;
        while(n<k){
            curr=curr.next;
            n++;
        }
        int i=1;
        int j=1;
        ListNode slow =head;
        ListNode fast=head;
        while((j-i)<k){
            j++;
            fast=fast.next;
        }
        while(fast!=null ){
            slow=slow.next;
            fast=fast.next;
        }
        int temp=slow.val;
        slow.val=curr.val;
        curr.val=temp;
        return head;

    }
}