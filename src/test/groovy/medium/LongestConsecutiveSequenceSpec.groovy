package medium

import spock.lang.Specification
import spock.lang.Unroll

class LongestConsecutiveSequenceSpec extends Specification {

    @Unroll
    def "should find longest consecutive sequence #result for array #nums"() {
        expect:
        new LongestConsecutiveSequence().longestConsecutive(nums as int[]) == result
        where:
        nums                           || result
        [100, 4, 200, 1, 3, 2]         || 4
        [0, 3, 7, 2, 5, 8, 4, 6, 0, 1] || 9
        [1, 0, 1, 2]                   || 3
        [5, 4, 3, 2, 1]                || 5
        [-3, -2, -1, 0, 1]             || 5
        [10, 20, 30]                   || 1
        [1, 1, 1, 1]                   || 1
        [-1, -1, -2]                   || 2
        [2, 2, 3, 3, 4, 4]             || 3
        [9, 1, 2, 3]                   || 3
        [1, 2, 3, 9]                   || 3
        [1, 2, 9, 10, 11, 20]          || 3
        [5]                            || 1
        []                             || 0
    }

    @Unroll
    def "should not overflow on boundary values and return #result for array #nums"() {
        expect:
        new LongestConsecutiveSequence().longestConsecutiveBruteForce(nums as int[]) == result
        where:
        nums                                                                         || result
        [Integer.MIN_VALUE, Integer.MAX_VALUE]                                       || 1
        [Integer.MAX_VALUE, Integer.MAX_VALUE]                                       || 1
        [Integer.MIN_VALUE, Integer.MIN_VALUE]                                       || 1
        [Integer.MAX_VALUE - 1, Integer.MAX_VALUE]                                   || 2
        [Integer.MIN_VALUE, Integer.MIN_VALUE + 1]                                   || 2
        [Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE] || 1
        [Integer.MAX_VALUE, 0, Integer.MIN_VALUE]                                    || 1
    }
}
