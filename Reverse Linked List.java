class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode pre = null;
        ListNode temp = head;
        while(temp != null){
            ListNode forward = temp.next;
            temp.next = pre;
            pre = temp;
            temp = forward;
        }
        return pre;
    }
}