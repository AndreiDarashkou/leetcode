package medium


import spock.lang.Specification
import spock.lang.Unroll

class FourSumSpec extends Specification {

    @Unroll
    def "four Sum where nums=#nums and target=#target then expect: #expectedResult"() {
        expect:
        FourSum.fourSum(nums as int[], target) == expectedResult
        FourSum.fourSumBruteForce(nums as int[], target) as Set == expectedResult as Set
        where:
        nums                                             | target     || expectedResult
        [0, 0, 0, 0]                                     | 0          || [[0, 0, 0, 0]]
        [1, 1, 0, 0]                                     | 0          || []
        [1, 1, 0, 0]                                     | 2          || [[0, 0, 1, 1]]
        [1, 1, 0, 0, 1]                                  | 2          || [[0, 0, 1, 1]]
        [1, 0, -1, 0, -2, 2]                             | 0          || [[-2, -1, 1, 2], [-2, 0, 0, 2], [-1, 0, 0, 1]]
        [2, 2, 2, 2, 2]                                  | 8          || [[2, 2, 2, 2]]
        [-3, -1, 0, 2, 4, 5]                             | 0          || [[-3, -1, 0, 4]]
        [-2, -1, -1, 1, 1, 2, 2]                         | 0          || [[-2, -1, 1, 2], [-1, -1, 1, 1]]
        [1000000000, 1000000000, 1000000000, 1000000000] | -294967296 || []
    }
}