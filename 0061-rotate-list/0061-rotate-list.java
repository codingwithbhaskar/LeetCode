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
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0 || head==null || head.next==null)
            return head;
        int n=1;
        ListNode curr=head;
        while(curr.next!=null)
        {
            n++;
            curr=curr.next;
        }
        k=k%n;
        if(k==0)
            return head;
        curr.next=head;
        ListNode newtail=head;
        for(int i=0;i<n-k-1;i++)
        {
            newtail=newtail.next;
        }
        ListNode newhead=newtail.next;
        newtail.next=null;
        
        return newhead;
    }
}