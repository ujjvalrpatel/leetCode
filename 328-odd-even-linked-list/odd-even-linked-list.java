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
    public ListNode oddEvenList(ListNode head) {
        if(head==null)return null;
        if(head.next==null||head.next.next==null)return head;
        ListNode temp2=head.next;
        ListNode even=head.next;
        ListNode temp1=head;
        while(temp2!=null && temp2.next!=null){
        temp1.next=temp2.next;
        temp1=temp1.next;
        if(temp1!=null){
        temp2.next=temp1.next;
        temp2=temp2.next;}
        }
        temp1.next=even;
        return head;


    }
}