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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode pre=dummy;
        while(pre.next!=null && pre.next.next!=null){
            ListNode a=pre.next;
            ListNode b=a.next;
            a.next=b.next;
b.next=a;
pre.next=b;
pre=a;
        }
        return dummy.next;
    }
}
