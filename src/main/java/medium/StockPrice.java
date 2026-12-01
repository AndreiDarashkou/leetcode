package medium;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class StockPrice {

    //what to do with size? it cannot grow all the time
    private final Map<Integer, Integer> map = new HashMap<>();
    private final TreeMap<Integer, Integer> tree = new TreeMap<>();

    private int currentTimestamp;

    public StockPrice() {

    }

    public void update(int timestamp, int price) {//O(logn) - fast
        Integer oldValue = map.put(timestamp, price);
        if (oldValue != null) {
            Integer counter = tree.get(oldValue);
            if (counter == 1) {
                tree.remove(oldValue);
            } else {
                tree.put(oldValue, counter - 1);
            }
        }
        if (tree.containsKey(price)) {
            tree.put(price, tree.get(price) + 1);
        } else {
            tree.put(price, 1);
        }
        if (currentTimestamp < timestamp) {
            currentTimestamp = timestamp;
        }
    }

    public int current() { //O(1)
        return map.get(currentTimestamp);
    }

    public int maximum() {//O(1)
        return tree.lastKey();
    }

    public int minimum() {//O(1)
        return tree.firstKey();
    }
}
