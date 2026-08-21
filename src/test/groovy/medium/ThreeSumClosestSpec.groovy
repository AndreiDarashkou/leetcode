package medium


import spock.lang.Specification
import spock.lang.Unroll

class ThreeSumClosestSpec extends Specification {

    @Unroll
    def "should return #result"() {
        expect:
        ThreeSumClosest.threeSumClosest(numbers as int[], target) == result
        ThreeSumClosest.threeSumClosestBruteForce(numbers as int[], target) == result
        where:
        numbers                                            | target || result
        [-1, 2, 1, -4]                                     | 1      || 2
        [0, 0, 0]                                          | 1      || 0
        [1, -5, -1, 5, 8]                                  | 20     || 14
        [1, -5, -2, 5, 8]                                  | 0      || 1
        [10, -20, -100, 55, 33, -1, 1, 0, 15, 18, 44, -25] | 0      || 0
    }
}
