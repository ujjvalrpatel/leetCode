/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        Map<ListNode,Integer> hm=new HashMap<>();
        ListNode temp=head;
        if(head==null)return null;
        while(temp.next!=null){
            if(!hm.containsKey(temp)){
                hm.put(temp,temp.val);
            }
            else{
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
}