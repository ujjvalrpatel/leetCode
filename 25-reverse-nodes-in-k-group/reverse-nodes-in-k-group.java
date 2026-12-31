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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k==1)return head;
        ListNode temp=head;
        int l=0;
        if(head.next==null)return head;
        while(temp!=null){
            l++;
            temp=temp.next;
        }
        l=l/k;
        if(l==0)return head;
        int k1=k;
        
        ListNode front=head.next;
        ListNode last=head;
        ListNode s=null;
        ListNode lx=null;
        head=null;
        while(l!=0){
            ListNode x=last;
            while(k1!=1){
                s=front.next;
                front.next=last;
                last=front;
                front=s;
                k1--;
                
            }
            if(head==null)head=last;
            if(lx!=null){
                lx.next=last;
            }
            lx=x;
            l--;
            last=front;
            if(s!=null){
                
                front=s.next;
            }
            k1=k;
            
        }
        lx.next=s;
        return head;
        
    }
}