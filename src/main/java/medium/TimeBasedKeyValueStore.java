package medium;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * https://leetcode.com/problems/time-based-key-value-store/description/
 */
public class TimeBasedKeyValueStore {

    public static class TimeMap {

        Map<String, Value> map = new HashMap<>();

        record Value(List<Integer> times, List<String> values) {

        }

        public TimeMap() {
        }

        public void set(String key, String value, int timestamp) {
            map.compute(key, (v, val) -> {
                if (val == null) {
                    val = new Value(new ArrayList<>(), new ArrayList<>());
                }
                val.times.add(timestamp);
                val.values.add(value);
                return val;
            });
        }

        public String get(String key, int timestamp) {
            Value values = map.get(key);
            if (values == null) {
                return "";
            }
            for (int i = values.times.size() - 1; i >= 0; i--) {
                if (values.times.get(i) <= timestamp) {
                    return values.values().get(i);
                }
            }
            return "";
        }
    }

}
