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
    public ListNode mid(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public ListNode reverse(ListNode prev,ListNode curr){
        if(curr==null){
            return prev;
        }
        ListNode forward=curr.next;
        curr.next=prev;
        prev=curr;
        return reverse(prev,forward);
    }
    public boolean isPalindrome(ListNode head) {
        ListNode midNode=mid(head);
        ListNode left=head;
        ListNode right=reverse(midNode,midNode.next);
        while(left!=midNode){
            if(left.val!=right.val){
                return false;
            }
            left=left.next;
            right=right.next;
        }

        return true;
    }
}