package medium;

import java.util.HashMap;
import java.util.Map;

//https://leetcode.com/problems/contiguous-array/description/?envType=daily-question&envId=2024-03-16
public class ContiguousArray {

    public static int findMaxLength(int[] nums) {
        if (nums == null || nums.length == 1) {
            return 0;
        }
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = nums[i] == 1 ? sum + 1 : sum - 1;
            if (map.containsKey(sum)) {
                max = Math.max(max, i - map.get(sum));
            } else {
                map.put(sum, i);
            }
            if (sum == 0) {
                max = i + 1;
            }
        }
        return max;
    }

}
