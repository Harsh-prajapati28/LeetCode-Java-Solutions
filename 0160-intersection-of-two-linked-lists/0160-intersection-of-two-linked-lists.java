/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a=headA;
        ListNode b=headB;
        while(a!=null && b!=null){
            a=a.next;
            b=b.next;
        }
        if(a==null){
            int blen=0;
            while(b!=null){
               b= b.next;
                blen++;
            }
            while(blen>0){
                headB=headB.next;
                blen--;
            }
        }
        else{
             int alen=0;
            while(a!=null){
               a= a.next;
                alen++;
            }
            while(alen>0){
                headA=headA.next;
                alen--;
            }
        }
        a=headA;
        b=headB;
        while(a!=null){
            if(a==b){
                return a;
            }
            a=a.next;
            b=b.next;
        }
        return null;
    }
}