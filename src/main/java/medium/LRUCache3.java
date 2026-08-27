package medium;

import java.util.HashMap;
import java.util.Map;

public class LRUCache3 {

    private final int capacity;

    private final Map<Integer, Node> cache;
    private Node first;
    private Node last;

    public LRUCache3(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity should be more than 0");
        }
        this.cache = new HashMap<>(capacity + 1, 1.0f);
        this.capacity = capacity;
        this.first = new Node();
        this.last = new Node();
        first.next = last;
        last.prev = first;
    }

    public void put(Integer key, Integer value) {
        Node node = cache.get(key);
        if (node != null && node != first) { //just refresh
            node.val = value;
            Node prev = node.prev;//c
            Node next = node.next;//e
            // [a,b,c,e,f,X] -> a,b,c,e,f
            if (next != null) {
                next.prev = prev;
                prev.next = next;
            } else {
                prev.next = null;
                last = prev;
            }
            // a,b,c,e,f -> X,a,b,c,e,f
            node.prev = null;
            node.next = first;
            first = node;

            return;
        }
        if (cache.size() >= capacity) {
            //a,b,c,d -> a,b,c
            Node prev = last.prev;
            prev.next = null;
            last.prev = null;

            cache.remove(last.val);
        }
        node = new Node();
        node.val = value;
        node.next = first;
        first.prev = null;
        first = node;

        cache.put(key, node);
    }

    public Integer get(Integer key) {
        Node node = cache.get(key);
        if (node != null) {
            Node prev = node.prev;//c
            Node next = node.next;//e
            if (prev == null && next == null) {
                return node.val;
            }
            if (node == first) {
                return node.val;
            }

            // [a,b,c,e,f,X] -> a,b,c,e,f
            if (next != null) {
                next.prev = prev;
                prev.next = next;
            } else {
                prev.next = null;
                last = prev;
            }
            // a,b,c,e,f -> X,a,b,c,e,f
            node.prev = null;
            node.next = first;
            first = node;

            return node.val;
        }
        return -1;
    }

    private static class Node {
        int val;
        Node prev;
        Node next;
    }
}