/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode temp1=headA;
        ListNode temp2=headB;
        int lenA=0;
        int lenB=0;
        while(temp1!=null||temp2!=null){
            if(temp1!=null){
                lenA++;
                temp1=temp1.next;
            }
            if(temp2!=null){
                lenB++;
                temp2=temp2.next;
            }
        }
        if(lenA>lenB){
            while(lenA!=lenB){
                lenA--;
                headA=headA.next;
            }
        }
        if(lenA<lenB){
            while(lenA!=lenB){
                lenB--;
                headB=headB.next;
            }
        }
        while(headA!=null&&headA!=headB){
            headA=headA.next;
            headB=headB.next;
        }
        if(headA==null)return null;
        return headA;
    }
}