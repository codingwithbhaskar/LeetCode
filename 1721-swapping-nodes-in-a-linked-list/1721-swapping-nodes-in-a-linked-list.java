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
    public ListNode swapNodes(ListNode head, int k) {
        if(head==null || head.next==null)
        {
            return head;
        }
        ListNode temp=head;
        int length=1;
        while(temp!=null)
        {
            length++;
            temp=temp.next;
        }
        ListNode first=head;
        for(int i=1;i<k;i++){
            first=first.next;
        }

        ListNode second=head;
        for(int i=1;i<length-k;i++)
        {
            second=second.next;
        }
        int data=first.val;
        first.val=second.val;
        second.val=data;

        return head;

    }
}