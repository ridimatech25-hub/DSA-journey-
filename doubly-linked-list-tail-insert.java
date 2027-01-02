
class Node {
    int data;
    Node next;
    Node prev;
    Node(int x) {
        data = x;
        next = null;
        prev = null;
    }
}
class Solution {
    public Node insertInTail(Node head, int data) {
        // code here
        Node temp = head;
        while(temp.next!=null){
            temp=temp.next; 
        }
        Node node1=new Node(data);
        temp.next = node1;
        node1.prev = temp;
        temp = node1;
        return head;
    }
}