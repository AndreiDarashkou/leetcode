package medium;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * https://leetcode.com/problems/time-based-key-value-store/description/
 */
public class TimeBasedKeyValueStore {

    public static class TimeMap {

        Map<String, TreeMap<Integer, String>> map = new ConcurrentHashMap<>();

        public TimeMap() {
        }

        public void set(String key, String value, int timestamp) {
            map.compute(key, (v, integerStringMap) -> {
                if (integerStringMap == null) {
                    integerStringMap = new TreeMap<>();
                }
                integerStringMap.put(timestamp, value);
                return integerStringMap;
            });
        }

        public String get(String key, int timestamp) {
            TreeMap<Integer, String> timestamps = map.get(key);
            if (timestamps == null) {
                return "";
            }
            Integer floorKey = timestamps.floorKey(timestamp);
            if (floorKey == null) {
                return "";
            }
            return timestamps.getOrDefault(floorKey, "");
        }
    }

}
