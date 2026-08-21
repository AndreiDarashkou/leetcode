package medium;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

/**
 * Given an integer array nums of length n and an integer target, find three integers at distinct indices in nums such that the sum is closest to target.
 * <p>
 * Return the sum of the three integers.
 * <p>
 * You may assume that each input would have exactly one solution.
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [-1,2,1,-4], target = 1
 * Output: 2
 * Explanation: The sum that is closest to the target is 2. (-1 + 2 + 1 = 2).
 * Example 2:
 * <p>
 * Input: nums = [0,0,0], target = 1
 * Output: 0
 * Explanation: The sum that is closest to the target is 0. (0 + 0 + 0 = 0).
 * <p>
 * Constraints:
 * <p>
 * 3 <= nums.length <= 500
 * -1000 <= nums[i] <= 1000
 * -10^4 <= target <= 10^4
 */
public class ThreeSumClosest {

    //O(n^2) complexity, O(1) memory
    static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums); //O(nLogN)

        int minDelta = Integer.MAX_VALUE;
        int result = 0;

        for (int i = 0; i < nums.length - 2; i++) {
            int fixed = nums[i];
            for (int j = i + 1, k = nums.length - 1; j < k;) {
                int left = nums[j];
                int right = nums[k];

                int sum = fixed + left + right;
                int delta = sum - target;
                delta = delta < 0 ? -delta : delta;
                if (delta < minDelta) {
                    minDelta = delta;
                    result = sum;
                }
                if (sum > target) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result;
    }

    //O(n^3) complexity, O(1) memory
    static int threeSumClosestBruteForce(int[] nums, int target) {
        int closest = Integer.MIN_VALUE;
        int closestDelta = 0;

        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    int sum = nums[i] + nums[j] + nums[k];
                    int delta = sum - target;
                    delta = delta < 0 ? -delta : delta;
                    if (closest == Integer.MIN_VALUE || delta < closestDelta) {
                        closest = sum;
                        closestDelta = delta;
                    }
                }
            }
        }
        return closest;
    }

}
