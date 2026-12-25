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
    public ListNode reverseList(ListNode head) {
        ListNode temp=head;
        if(head==null)return null;
        if(head.next==null)return head;
        temp=head.next;
        head.next=null;
        while(temp!=null){
            ListNode s=temp.next;
            temp.next=head;
            head=temp;
            temp=s;
        }
        return head;
    }
}