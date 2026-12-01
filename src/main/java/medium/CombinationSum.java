package medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <a href="https://leetcode.com/problems/combination-sum/?q=Maximum+Depth+of+Binary+Tree">link</a>
 * <p>
 * Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order.
 * <p>
 * The same number may be chosen from candidates an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.
 * <p>
 * The test cases are generated such that the number of unique combinations that sum up to target is less than 150 combinations for the given input.
 */
public class CombinationSum {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        //[1,2,3], 1 -> [[1]]
        //[1,2,3], 2 -> [[2]]
        //[1,2,3], 3 -> [[3]]
        //[1,2,3], 4 -> [[1, 3]]
        //[1,2,3], 5 -> [[2,3]]
        //[1,2,3], 6 -> [[1,2,3]]
        //[1,2,3,1,2], 2 -> [[1,1], [2]]
        //[1,2,3,1,2], 3 -> [[1,2], [3]]
        //[1,2,3,1,2], 4 -> [[1,1,2], [2,2], [1,3]]

        // [1,2,3,1,2] -> (target - 1) in [2,3,1,2] -> ((target - 1) - 2) in [3,1,2] -> ect

        List<List<Integer>> combinations = new ArrayList<>();
        if(candidates.length == 0) {
            return combinations;
        }
        if (candidates.length == 1 && candidates[0] == target) {
            combinations.add(List.of(target));
            return combinations;
        }
        backtracking(candidates, target, 0, null, combinations);

        return combinations;
    }

    void backtracking(int[] candidates, int target, int startIndex, List<Integer> values, List<List<Integer>> combinations) {
        if (values == null) {
            values = new ArrayList<>();
        }
        if (target < 0) {
            return;
        }
        if (target == 0) {
            combinations.add(new ArrayList<>(values));
            return;
        }
        for (int index = startIndex; index < candidates.length; index++) {
            values.add(candidates[index]);
            backtracking(candidates, target - candidates[index], index, values, combinations);
            values.removeLast();
        }
    }

}
