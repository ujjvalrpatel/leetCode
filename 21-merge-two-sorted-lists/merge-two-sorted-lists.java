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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
           ListNode head1=new ListNode(0);
           ListNode head=head1;
           while(list1!=null||list2!=null){
            if(list1==null){
                while(list2!=null){
                    head.next=list2;
                    head=head.next;
                    list2=list2.next;
                }
                break;
            }
            else if(list2==null){
                while(list1!=null){
                    head.next=list1;
                    head=head.next;
                    list1=list1.next;
                }
                break;
            }
            if(list1.val<=list2.val){
                head.next=list1;
                head=head.next;
                list1=list1.next;
            }
            else{
                head.next=list2;
                head=head.next;
                list2=list2.next;
            }
           }  
           return head1.next;
    }
}