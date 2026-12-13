class LRUCache {
    private class Node {
        int key;
        int val;
        Node prev;
        Node next;
    }

    Map<Integer, Node> nodeMap;
    Node head;
    Node tail;
    int capacity;

    public LRUCache(int capacity) {
        nodeMap = new HashMap<>();
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if (nodeMap.containsKey(key)) {
            Node currNode = nodeMap.get(key);
            currNode.prev.next = currNode.next;
            currNode.next.prev = currNode.prev;

            Node headNext = head.next;
            head.next = currNode;
            headNext.prev = currNode;
            currNode.next = headNext;
            currNode.prev = head;

            return currNode.val;
        } else {
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if (nodeMap.containsKey(key)) {
            Node currNode = nodeMap.get(key);
            currNode.prev.next = currNode.next;
            currNode.next.prev = currNode.prev;

            Node headNext = head.next;
            head.next = currNode;
            headNext.prev = currNode;
            currNode.next = headNext;
            currNode.prev = head;

            currNode.val = value;
        } else {
            if (nodeMap.size() >= capacity) {
                Node delNode = tail.prev;
                delNode.prev.next = tail;
                tail.prev = delNode.prev;

                delNode.prev = null;
                delNode.next = null;
                nodeMap.remove(delNode.key);
            }

            Node newNode = new Node();
            newNode.key = key;
            newNode.val = value;

            Node headNext = head.next;
            head.next = newNode;
            headNext.prev = newNode;
            newNode.next = headNext;
            newNode.prev = head;

            nodeMap.put(key, newNode);
        }
    }
}
