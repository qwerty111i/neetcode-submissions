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
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode list : lists) {
            if (list != null) minHeap.offer(list);
        }

        ListNode retList = new ListNode();
        ListNode curr = retList;
        while (minHeap.size() > 0) {
            curr.next = minHeap.poll();
            curr = curr.next;
            if (curr.next != null) {
                minHeap.offer(curr.next);
            }

            
            curr.next = null;
        }

        return retList.next;
    }
}
