package medium

import spock.lang.Specification
import spock.lang.Unroll

class ContiguousArraySpec extends Specification {

    @Unroll
    def "should return max length #result for array nums"() {
        expect:
        ContiguousArray.findMaxLength(nums as int[]) == result
        where:
        nums                                                                                                                                                                                                                                                                                                         | result
        [1]                                                                                                                                                                                                                                                                                                          | 0
        [1, 0]                                                                                                                                                                                                                                                                                                       | 2
        [0, 1, 0]                                                                                                                                                                                                                                                                                                    | 2
        [1, 0, 1, 0]                                                                                                                                                                                                                                                                                                 | 4
        [0, 0, 0, 0, 1, 0, 0, 0, 1]                                                                                                                                                                                                                                                                                  | 2
        [0, 0, 0, 1, 0, 0, 0, 1, 0, 1, 0, 1]                                                                                                                                                                                                                                                                            | 6
        [1, 1, 1, 1, 1, 1, 1, 1]                                                                                                                                                                                                                                                                                     | 0
        [1, 0, 0, 0, 1, 1, 1, 0]                                                                                                                                                                                                                                                                                     | 8
        [0, 0, 1, 0, 0, 0, 1, 1]                                                                                                                                                                                                                                                                                     | 6
        [1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 1, 0, 0, 1, 1, 1, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1, 1, 1, 0, 0, 1, 0, 1, 1] | 94
    }
}
