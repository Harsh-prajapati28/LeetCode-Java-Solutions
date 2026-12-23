/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node curr=head;
        while(curr!=null){

            if(curr.child!=null){
                Node forward=curr.next;
                curr.next=curr.child;
                curr.child.prev=curr;
                curr.child=null;
                Node temp=curr.next;

                while( temp.next!=null){
                    temp=temp.next;
                }
                if(forward!=null){
                    temp.next=forward;
                forward.prev=temp;
                }
                
            }
            curr=curr.next;
            
        }
        return head;
    }
}