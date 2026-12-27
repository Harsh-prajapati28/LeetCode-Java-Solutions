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
    static class Pair{
        int val;
        int index;
        Pair(int val,int index){
            this.val=val;
            this.index=index;
        }
    }
    private int size(ListNode head){
        ListNode temp=head;
        int size=0;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        return size;
    }
    public int[] nextLargerNodes(ListNode head) {
        int size=size(head);
        int[] ans=new int[size];
        Stack<Pair>st=new Stack<>();
        ListNode temp=head;
        int i=0;
        while(temp!=null){
            if(st.isEmpty()){
                st.push(new Pair(temp.val,i));
            }
            else{
                while(!st.isEmpty() && st.peek().val<temp.val){
                    ans[st.peek().index]=temp.val;
                    st.pop();
                }
                st.push(new Pair(temp.val,i));
            }
            temp=temp.next;
            i++;

        }
        return ans;
    }
}