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
            int lo = 0;
            int hi = values.times.size() - 1;
            int found = -1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (values.times.get(mid) <= timestamp) {
                    found = mid;
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            return found < 0 ? "" : values.values().get(found);
        }
    }

}
