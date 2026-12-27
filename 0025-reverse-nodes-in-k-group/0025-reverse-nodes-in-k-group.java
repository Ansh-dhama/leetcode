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
    public ListNode reverseKGroup(ListNode head, int k) {
        
        int count = 0;
        ListNode temp = head;

        while(temp != null) {
            count++;
            temp = temp.next;
        }

        int target =count /k;

        ListNode dummy = new ListNode(-1);
        ListNode prevStart = dummy;
        temp = head;
        System.out.println(target);

        for(int i =0;i<target;i++){
            ListNode next = temp;

            ListNode start = reverse(temp , k);

            prevStart.next = start;
            prevStart = next;
            temp = next.next;
        }

        return dummy.next;
    }
    private ListNode reverse(ListNode node , int k ){
        ListNode temp = node;
        ListNode prev = null;

        for(int i =0;i<k && temp != null;i++){
            ListNode next = temp.next;

            temp.next = prev;
            prev = temp;
            temp = next;
        }
        node.next = temp;
        return prev;

    }
}