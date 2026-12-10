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
    public int getDecimalValue(ListNode head) {
        if(head==null)
        return 0;
        ListNode current=head;
        int total=0;
        while(current!=null){
total=(total*2)+current.val;
current=current.next;
        }
        return total;

    }
}
