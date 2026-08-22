package easy

import spock.lang.Specification
import spock.lang.Unroll

class TwoSumSpec extends Specification {

    @Unroll
    def "should find indexes #result for array #nums and target #target"() {
        expect:
        new TwoSum().twoSum(nums as int[], target) == result as int[]
        where:
        nums                 | target || result
        [2, 7, 11, 15]       | 9      || [0, 1]
        [3, 2, 4]            | 6      || [1, 2]
        [3, 3]               | 6      || [0, 1]
        [1, 2]               | 3      || [0, 1]
        [0, 0]               | 0      || [0, 1]
        [0, 4, 3, 0]         | 0      || [0, 3]
        [2, 5, 5, 11]        | 10     || [1, 2]
        [-3, 4, 3, 90]       | 0      || [0, 2]
        [-1, -2, -3, -4, -5] | -8     || [2, 4]
        [-10, 7, 19, 15]     | 5      || [0, 3]
        [5, 75, 25]          | 100    || [1, 2]
    }

    @Unroll
    def "should find indexes #result for array #nums and target #target with two maps"() {
        expect:
        new TwoSum().twoSumMaps(nums as int[], target) == result as int[]
        where:
        nums                 | target || result
        [2, 7, 11, 15]       | 9      || [0, 1]
        [3, 2, 4]            | 6      || [1, 2]
        [3, 3]               | 6      || [0, 1]
        [1, 2]               | 3      || [0, 1]
        [0, 0]               | 0      || [0, 1]
        [0, 4, 3, 0]         | 0      || [0, 3]
        [2, 5, 5, 11]        | 10     || [1, 2]
        [-3, 4, 3, 90]       | 0      || [0, 2]
        [-1, -2, -3, -4, -5] | -8     || [2, 4]
        [-10, 7, 19, 15]     | 5      || [0, 3]
        [5, 75, 25]          | 100    || [1, 2]
    }

    @Unroll
    def "should return empty array when no pair sums to #target for array #nums"() {
        expect:
        new TwoSum().twoSum(nums as int[], target) == [] as int[]
        new TwoSum().twoSumMaps(nums as int[], target) == [] as int[]
        where:
        nums      | target
        [1, 2, 3] | 100
        [5]       | 5
        [1]       | 2
        []        | 0
    }
}
