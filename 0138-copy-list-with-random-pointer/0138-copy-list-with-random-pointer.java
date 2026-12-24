/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
       Node temp=head;
       while(temp!=null){
         Node newNode =new Node(temp.val);
         newNode.next=temp.next;
         temp.next=newNode;
         temp=newNode.next;
       }
       temp=head;
       while(temp!=null){
        Node newNode=temp.next;
        Node oldNode=temp;
         if(oldNode.random!=null){
            newNode.random=oldNode.random.next;
       }
         temp=newNode.next;
       }
        
       temp=head;
       Node copyHead=head.next;
       while(temp!=null){
           Node newNode=temp.next;
           Node oldNode=temp;
           oldNode.next=newNode.next;
           if(newNode.next!=null){
            newNode.next=newNode.next.next;
           }
          temp=temp.next; 
       }

        return copyHead;
    }
}