package medium;

import java.util.*;

/**
 * https://leetcode.com/problems/longest-consecutive-sequence/description/
 */
public class LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for (int value : nums) {
            set.add(value);
        }
        int remaining = set.size();
        int maxCounter = 1;
        for (Integer value : set) {
            if (set.contains(value - 1)) {
                continue;
            }
            if (remaining < maxCounter) {
                break;
            }
            int counter = 1;
            while (set.contains(value + 1)) {
                counter++;
                value++;
            }
            if (counter > maxCounter) {
                maxCounter = counter;
            }
            remaining -= counter;
        }
        return maxCounter;
    }

    public int longestConsecutiveBruteForce(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        Arrays.sort(nums);
        int counter = 1;
        int maxCounter = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                counter++;
                continue;
            }
            if (nums[i] == nums[i - 1]) {
                continue;
            }
            if (counter > maxCounter) {
                maxCounter = counter;
            }
            counter = 1;
        }
        return Math.max(counter, maxCounter);
    }
}
