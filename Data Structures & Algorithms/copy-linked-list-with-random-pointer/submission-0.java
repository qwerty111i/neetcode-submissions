/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> nodeMap = new HashMap<>();
        Node curr = head;
        while (curr != null) {
            Node newCurr = new Node(curr.val);
            nodeMap.put(curr, newCurr);

            curr = curr.next;
        }

        Node node = head;
        while (node != null) {
            Node currNode = nodeMap.get(node);

            if (node.next != null) {
                currNode.next = nodeMap.get(node.next);
            }

            if (node.random != null) {
                currNode.random = nodeMap.get(node.random);
            }

            node = node.next;
        }

        return nodeMap.get(head);
    }
}
