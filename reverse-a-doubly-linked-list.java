
class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class Solution {
    public Node reverse(Node head) {
        // code here
        if(head==null){
            return head;
        }
        Node temp = head;
        Node back = null;
        
        while(temp != null){
            temp.prev= temp.next;
            temp.next = back;
            back = temp;
            temp = temp.prev;
        }
     return back;
    }
}