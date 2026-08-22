package easy;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * https://leetcode.com/problems/two-sum/
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> mapValues = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mapValues.put(nums[i], i); // [3,2,4] -> 3:0, 2:1, 4:2
        }
        for (int i = 0; i < nums.length; i++) {
            int delta = target - nums[i];

            if (mapValues.containsKey(delta) && mapValues.get(delta) != i) {
                return new int[]{i, mapValues.get(delta)};
            }
        }
        return new int[]{};
    }

    public int[] twoSumMaps(int[] nums, int target) {
        Map<Integer, Integer> mapValues = new HashMap<>();
        Map<Integer, Integer> mapIndexes = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mapValues.put(nums[i], i);
            mapIndexes.put(i, nums[i]);
        }
        for (Map.Entry<Integer, Integer> entry : mapIndexes.entrySet()) {
            int delta = target - entry.getValue();
            if (mapValues.containsKey(delta) && !Objects.equals(mapValues.get(delta), entry.getKey())) {
                return new int[]{entry.getKey(), mapValues.get(delta)};
            }
        }
        return new int[]{};
    }
}
