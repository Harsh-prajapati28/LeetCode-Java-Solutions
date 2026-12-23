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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] ans=new int[2];
        int prevVal=-1;
        int i=1;
        ListNode curr=head;
        int firstCritical=-1;
        int prevCritical=-1;
        int minDistance=Integer.MAX_VALUE;
        int maxDistance=-1;
        while(curr.next!=null){
            int nextVal=curr.next.val;
            if((curr.val<nextVal && curr.val<prevVal && prevVal!=-1)  || (curr.val>nextVal && curr.val>prevVal && prevVal!=-1)){
                if(firstCritical==-1){
                    firstCritical=i;
                }
                else{
                     maxDistance=i-firstCritical;
                     minDistance=Math.min(minDistance,i-prevCritical);
                }
                prevCritical=i;
            }
            i++;
            prevVal=curr.val;
            curr=curr.next;
        }
        ans[1]=maxDistance;
        if(minDistance==Integer.MAX_VALUE)ans[0]=-1;
        else  ans[0]=minDistance;
        return ans;
    }
}