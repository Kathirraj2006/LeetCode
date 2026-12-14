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
        if(head==null||k==0)
        return head;
        ListNode temp=head;
        int size=1;
        Stack<ListNode> s=new Stack<>();
        while(temp.next!=null){
            s.push(temp);
            temp=temp.next;
            size++;
        }
        k=k%size;
        int count=0;
        while(count<k&&s.size()>0){
            ListNode curr=s.pop();
            curr.next.next=head;
            head=curr.next;
            curr.next=null;
            count++;
        }
        return head;
    }
}
