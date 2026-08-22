package medium;

import java.util.*;

/**
 * <a href="https://leetcode.com/problems/4sum/description/">4sum</a>
 * <p>
 * Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:
 * <p>
 * 0 <= a, b, c, d < n
 * a, b, c, and d are distinct.
 * nums[a] + nums[b] + nums[c] + nums[d] == target
 * You may return the answer in any order.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [1,0,-1,0,-2,2], target = 0
 * Output: [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
 * Example 2:
 * <p>
 * Input: nums = [2,2,2,2,2], target = 8
 * Output: [[2,2,2,2]]
 * <p>
 * <p>
 * Constraints:
 * <p>
 * 1 <= nums.length <= 200
 * -10^9 <= nums[i] <= 10^9
 * -10^9 <= target <= 10^9
 */
public class FourSum {

    //O(n^3) time complexity
    public static List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int a = 0; a < nums.length - 3; a++) {
            int one = nums[a];
            if (a > 0 && one == nums[a - 1]) {
                continue;
            }

            for (int b = a + 1; b < nums.length - 2; b++) {
                int two = nums[b];
                if (b > a + 1 && two == nums[b - 1]) {
                    continue;
                }

                int c = b + 1;
                int d = nums.length - 1;

                while (c < d) {
                    int three = nums[c];
                    int four = nums[d];
                    long sum = (long) one + two + three + four;
                    if (sum == target) {
                        result.add(List.of(one, two, three, four));
                        while (c < d && nums[c] == three) { //skip duplications
                            c++; //move to increase value
                        }
                        while (d > c && nums[d] == four) { //skip duplications
                            d--; //move to decrease value
                        }
                    } else if (sum < target) {
                        c++; //move to increase value
                    } else {
                        d--; //move to decrease value
                    }
                }
            }
        }
        return result;
    }

    //O(n^4) time complexity
    public static List<List<Integer>> fourSumBruteForce(int[] nums, int target) {
        Set<List<Integer>> result = new HashSet<>();

        for (int i = 0; i < nums.length - 3; i++) {
            for (int j = i + 1; j < nums.length - 2; j++) {
                for (int k = j + 1; k < nums.length - 1; k++) {
                    for (int x = k + 1; x < nums.length; x++) {
                        long sum = (long) nums[i] + nums[j] + nums[k] + nums[x];
                        if (sum != target) {
                            continue;
                        }
                        List<Integer> quadruplet = new ArrayList<>();
                        quadruplet.add(nums[i]);
                        quadruplet.add(nums[j]);
                        quadruplet.add(nums[k]);
                        quadruplet.add(nums[x]);
                        quadruplet.sort(Integer::compare);

                        result.add(quadruplet);
                    }
                }
            }
        }
        return result.stream().toList();
    }
}
