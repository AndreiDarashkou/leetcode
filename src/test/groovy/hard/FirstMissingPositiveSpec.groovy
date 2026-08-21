package hard


import spock.lang.Specification
import spock.lang.Unroll

class FirstMissingPositiveSpec extends Specification {

    @Unroll
    def "should find missing positive value #result"() {
        expect:
        FirstMissingPositive.firstMissingPositive(input as int[]) == result
        FirstMissingPositive.firstMissingPositive2(input as int[]) == result
        FirstMissingPositive.firstMissingPositive3(input as int[]) == result
        where:
        input                        || result
        [0, 1, 2]                    || 3
        [-1, -5, -10]                || 1
        [-1, 1, 5]                   || 2
        [1, 2, 3, 4, 6, 7, 5]        || 8
        [7, 8, 9, 11, 12]            || 1
        [3, 4, -1, 1]                || 2
        []                           || 1
        [-1, -100, 0]                || 1
        [1, 4, 2, 0]                 || 3
        [0, 2, 2, 1, 1]              || 3
        [2, 1]                       || 3
        [1, 2, 3, 10, 2147483647, 9] || 4
        [3, 4, -1, 1, -5, 5]         || 2
        [1, 2, 3]                    || 4
    }
}
