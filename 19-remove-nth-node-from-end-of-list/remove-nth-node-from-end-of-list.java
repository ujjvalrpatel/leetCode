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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp=head;
        ListNode temp1=head;
        while(n!=0){
            n-=1;
            temp1=temp1.next;
        }
        if(temp1==null){
            return head.next;
        }
        while(temp1.next!=null){
            temp=temp.next;
            temp1=temp1.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}