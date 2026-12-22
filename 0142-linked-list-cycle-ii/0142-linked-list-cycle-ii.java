/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        HashMap<ListNode,Boolean> map=new HashMap<>();
        ListNode temp=head;
        while(temp!=null){
           if(!map.containsKey(temp)){
              map.put(temp,true);
           }
           else{
            return temp;
           }
           temp=temp.next;
        }
        return null;
    }
}