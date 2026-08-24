package medium;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * https://leetcode.com/problems/lru-cache/
 */
public class LRUCache {

    private final Cache cache;

    public LRUCache(int capacity) {
        this.cache = new Cache(capacity);
    }

    public int get(int key) {
        Integer value = cache.get(key);
        if (value != null) {
            return cache.putLast(key, value);
        }
        return -1;
    }

    public void put(int key, int value) {
        cache.putLast(key, value);
    }

    private static class Cache extends LinkedHashMap<Integer, Integer> {

        private final int capacity;

        Cache(int capacity) {
            this.capacity = capacity;
            super((int) Math.ceil(capacity / (double) 0.75f));
        }

        protected boolean removeEldestEntry(Map.Entry eldest) {
            return size() > capacity;
        }
    }
}
