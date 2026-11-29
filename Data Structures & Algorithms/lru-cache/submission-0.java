class LRUCache {
    private class Node {
        int key;
        int val;
        Node next;
        Node prev;
    }

    private Map<Integer, Node> lookupMap;
    private int capacity;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        lookupMap = new HashMap<>();
        head = new Node();
        tail = new Node();

        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if (lookupMap.containsKey(key)) {
            Node foundNode = lookupMap.get(key);

            Node prev = foundNode.prev;
            Node next = foundNode.next;

            prev.next = next;
            next.prev = prev;

            Node lastNode = tail.prev;
            lastNode.next = foundNode;
            foundNode.next = tail;
            foundNode.prev = lastNode;
            tail.prev = foundNode;

            return foundNode.val;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if (lookupMap.containsKey(key)) {
            Node lookupNode = lookupMap.get(key);
            Node prev = lookupNode.prev;
            Node next = lookupNode.next;

            prev.next = next;
            next.prev = prev;
        }

        Node newNode = new Node();
        newNode.key = key;
        newNode.val = value;

        tail.prev.next = newNode;
        newNode.prev = tail.prev;
        newNode.next = tail;
        tail.prev = newNode;

        lookupMap.put(key, newNode);

        if (lookupMap.size() > capacity) {
            Node removeNode = head.next;
            lookupMap.remove(removeNode.key);

            head.next.next.prev = head;
            head.next = head.next.next;
        }
    }
}
