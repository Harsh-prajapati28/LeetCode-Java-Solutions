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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] ans=new ListNode[k];
        ListNode curr=head;
        int size=0;
        while(curr!=null){
            curr=curr.next;
            size++;
        }
        int baseSize=size/k;
        int extraNodes=size%k;
        ListNode prev=null;
        curr=head;
        int ind=0;
        while(curr!=null){
            ans[ind]=curr;
            int width;
            if(extraNodes>0){
                width=baseSize+1;
                extraNodes--;
            }
            else{
               width=baseSize;
            }
            for(int i=1;i<=width;i++){
                prev=curr;
                curr=curr.next;
            }
            prev.next=null;
            prev=null;
            ind++;
        }
        return ans;
    }
}