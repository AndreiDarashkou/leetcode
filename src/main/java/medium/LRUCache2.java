package medium;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class LRUCache2 {

    private final Map<Integer, Integer> cache;
    private final Deque<Integer> deque;
    private final int capacity;

    public LRUCache2(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity should be more than 0");
        }
        this.cache = new HashMap<>(capacity + 1, 1.0f);
        this.capacity = capacity;
        this.deque = new LinkedList<>();
    }

    public Integer get(Integer key) {
        Integer value = cache.get(key);
        if (value != null) {
            deque.remove(key);
            deque.addLast(key);
            return value;
        }
        return -1;
    }

    public void put(Integer key, Integer value) {
        if (cache.containsKey(key)) {
            cache.put(key, value);
            deque.remove(key);
            deque.addLast(key);
            return;
        }
        if (cache.size() < capacity) {
            cache.put(key, value);
            deque.addLast(key);
        } else {
            Integer oldest = deque.removeFirst();
            cache.remove(oldest);
            deque.addLast(key);
            cache.put(key, value);
        }
    }
}