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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode ans=null;
        ListNode head=null;
        while(true){
            int min=Integer.MAX_VALUE;
            int minIndex=0;
        for(int i=0;i<lists.length;i++){
            if(lists[i]!=null){
                if(lists[i].val<=min){
                    min=lists[i].val;
                    minIndex=i;
                }
            }
        }
        if(min==Integer.MAX_VALUE){
            return head;
            
        }
        if(ans==null){ans=lists[minIndex];
        head=ans;}
        else{
            ans.next=lists[minIndex];
            ans=ans.next;
            }
        
        lists[minIndex]=lists[minIndex].next;
        }
        
    }
}