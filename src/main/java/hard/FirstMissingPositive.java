package hard;

import java.util.Arrays;

/**
 * {<a href="https://leetcode.com/problems/first-missing-positive/">First Missing Positive</a>}
 * <p>
 * Given an unsorted integer array nums. Return the smallest positive integer that is not present in nums.
 * <p>
 * You must implement an algorithm that runs in O(n) time and uses O(1) auxiliary space.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [1,2,0]
 * Output: 3
 * Explanation: The numbers in the range [1,2] are all in the array.
 * Example 2:
 * <p>
 * Input: nums = [3,4,-1,1]
 * Output: 2
 * Explanation: 1 is in the array but 2 is missing.
 * Example 3:
 * <p>
 * Input: nums = [7,8,9,11,12]
 * Output: 1
 * Explanation: The smallest positive integer 1 is missing.
 * <p>
 * Constraints:
 * <p>
 * 1 <= nums.length <= 10^5
 * -2^31 <= nums[i] <= 2^31 - 1
 */
public class FirstMissingPositive {

    //O(n log(n)) CPU, O(1) memory
    public static int firstMissingPositive(int[] nums) {
        int prev = 0;
        Arrays.sort(nums);
        for (int current : nums) {
            if (current <= 0 || prev == current) {
                continue;
            }
            if (current == prev + 1) {
                prev = current;
                continue;
            }
            break;
        }
        return prev + 1;
    }

    //O(n) CPU, O(n) memory
    public static int firstMissingPositive2(int[] nums) {
        boolean[] res = new boolean[nums.length + 1];

        for (int current : nums) {
            if (current <= 0 || current > nums.length) {
                continue;
            }
            res[current] = true;
        }

        for (int missing = 1; missing < res.length; missing++) {
            if (!res[missing]) {
                return missing;
            }
        }
        return nums.length + 1;
    }

    //O(n) CPU, O(1) memory
    public static int firstMissingPositive3(int[] nums) {
        int length = nums.length;
        for (int i = 0; i < length; i++) {
            while (nums[i] > 0 && nums[i] < length && nums[i] != nums[nums[i] - 1]) {
                int current = nums[i];
                int temp = nums[current - 1];
                nums[current - 1] = current;
                nums[i] = temp;
            }
        }

        for (int j = 0; j < length; j++) {
            if (nums[j] != j + 1) {
                return j + 1;
            }
        }
        return length + 1;
    }
}
