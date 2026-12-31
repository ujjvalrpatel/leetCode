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
        if(lists.length==0)return null;
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        for(ListNode node:lists){
            if(node!=null){
                pq.offer(node);
            }
        }
        ListNode ans=new ListNode(0);
        ListNode temp=ans;
        while(!pq.isEmpty()){
            ListNode x=pq.poll();
            temp.next=x;
            temp=temp.next;
            if(x.next!=null){
                pq.offer(x.next);
            }
        }
        return ans.next;
        
    }
}