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
        ArrayList<Integer>list=new ArrayList<>();
        while(curr.next!=null){
            int nextVal=curr.next.val;
            if((curr.val<nextVal && curr.val<prevVal && prevVal!=-1)  || (curr.val>nextVal && curr.val>prevVal && prevVal!=-1)){
                list.add(i);
            }
            i++;
            prevVal=curr.val;
            curr=curr.next;
        }
        if(list.size()>1){
            ans[1]=list.get(list.size()-1)-list.get(0);
        }
        else{
            ans[1]=-1;
        }
        int minDistance=Integer.MAX_VALUE;
        for(int j=0;j<list.size()-1;j++){
            minDistance=Math.min(minDistance,list.get(j+1)-list.get(j));
        }
        if(minDistance==Integer.MAX_VALUE)ans[0]=-1;
        else  ans[0]=minDistance;
        return ans;
    }
}