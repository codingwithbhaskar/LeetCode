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
    public ListNode reverse(ListNode head)
    {
        ListNode prev=null;
        ListNode next=null;
        ListNode curr=head;
        while(curr!=null)
        {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null || right==left)
            return head;

        ListNode dummy=new ListNode(0);
        dummy.next=head;

        ListNode prevLeft=dummy;

        for(int i=1;i<left;i++)
        {
            prevLeft=prevLeft.next;
        }

        ListNode subStart=prevLeft.next;
        ListNode rightNode=prevLeft;

        for(int i=left;i<=right;i++)
        {
            rightNode=rightNode.next;
        }
        
        ListNode tailPart=rightNode.next;
        rightNode.next=null;

        ListNode newSubHead=reverse(subStart);

        prevLeft.next=newSubHead;
        subStart.next=tailPart;

        return dummy.next;
    }
}