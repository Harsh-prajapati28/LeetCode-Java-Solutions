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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode num1=l1;
        ListNode num2=l2;
        ListNode ansHead=new ListNode(-1);
        ListNode ansTail=ansHead;
        int carry=0;
        while(num1!=null && num2!=null){
            int sum=num1.val+num2.val+carry;
            if(sum<=9){
                ansTail.next=new ListNode(sum);
                carry=0;
            }
            else{
                carry=sum/10;
                ansTail.next=new ListNode(sum%10);
            }
          num1=num1.next;
          num2=num2.next;
          ansTail=ansTail.next;
        }

        while(num1!=null){
            int sum=num1.val+carry;
            if(sum<=9){
                ansTail.next=new ListNode(sum);
                carry=0;
            }
            else{
                carry=sum/10;
                ansTail.next=new ListNode(sum%10);
            }
            num1=num1.next;
            ansTail=ansTail.next;
        }

        while(num2!=null){
            int sum=num2.val+carry;
            if(sum<=9){
                ansTail.next=new ListNode(sum);
                carry=0;
            }
            else{
                carry=sum/10;
                ansTail.next=new ListNode(sum%10);
            }
            num2=num2.next;
            ansTail=ansTail.next;
        }
        if(carry>0){
            ansTail.next=new ListNode(carry);
            ansTail=ansTail.next;
        }

        ansHead=ansHead.next;
        return ansHead;
    }
}