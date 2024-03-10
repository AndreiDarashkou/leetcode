package medium

import common.ListNode
import spock.lang.Specification
import spock.lang.Unroll

class AddTwoNumbersSpec extends Specification {

    @Unroll
    def "AddTwoNumbers"() {
        given:
        ListNode root1 = toLinkedList(list1)
        ListNode root2 = toLinkedList(list2)

        expect:
        AddTwoNumbers.addTwoNumbers(root1, root2) == toLinkedList(mergedList)
        where:
        list1                                                  | list2                       | mergedList
        [0]                                                    | [2, 5, 7]                   | [2, 5, 7]
        [0]                                                    | [0]                         | [0]
        [1, 2, 3]                                              | [0]                         | [1, 2, 3]
        [1, 2, 3]                                              | [1, 2, 3]                   | [2, 4, 6]
        [2, 4, 3]                                              | [5, 6, 4]                   | [7, 0, 8]
        [9, 9, 9, 9, 9, 9, 9]                                  | [9, 9, 9, 9]                | [8, 9, 9, 9, 0, 0, 0, 1]
        [1, 2, 3, 4, 5, 6, 7, 8, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1] | [1, 1, 1, 1]                | [2, 3, 4, 5, 5, 6, 7, 8, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1]
        [0, 8, 6, 5, 6, 8, 3, 5, 7]                            | [6, 7, 8, 0, 8, 5, 8, 9, 7] | [6, 5, 5, 6, 4, 4, 2, 5, 5, 1]
    }

    static def toLinkedList(List<Integer> values) {
        ListNode headNode
        values.reverse().each {
            headNode = new ListNode(it, headNode)
        }
        return headNode
    }
}
