package medium

import spock.lang.Specification
import spock.lang.Unroll

class FindKthLargestSpec extends Specification {

    def solution = new FindKthLargest()

    @Unroll
    def "should return #result as #k-th largest of #nums"() {
        expect:
        solution.findKthLargest(nums as int[], k) == result

        where:
        nums                          | k || result
        // классика с LeetCode
        [3, 2, 1, 5, 6, 4]            | 2 || 5
        [3, 2, 3, 1, 2, 4, 5, 5, 6]   | 4 || 4
        // один элемент
        [1]                           | 1 || 1
        // k = 1 — просто максимум
        [3, 2, 1, 5, 6, 4]            | 1 || 6
        [-1, -5, -3]                  | 1 || -1
        // k = n — просто минимум
        [3, 2, 1, 5, 6, 4]            | 6 || 1
        [2, 1]                        | 2 || 1
        // дубликаты считаются каждый за себя
        [1, 1, 1, 1]                  | 3 || 1
        [5, 5, 4, 4, 3]               | 2 || 5
        [5, 5, 4, 4, 3]               | 3 || 4
        [7, 7, 7, 1]                  | 4 || 1
        // отрицательные и ноль
        [-1, -2, -3, -4]              | 2 || -2
        [0, -1, 1]                    | 2 || 0
        // уже отсортирован по убыванию
        [9, 8, 7, 6, 5]               | 3 || 7
        // уже отсортирован по возрастанию — максимум приходит последним
        [1, 2, 3, 4, 5]               | 2 || 4
        // граничные значения int
        [Integer.MIN_VALUE, Integer.MAX_VALUE] | 1 || Integer.MAX_VALUE
        [Integer.MIN_VALUE, Integer.MAX_VALUE] | 2 || Integer.MIN_VALUE
    }

    @Unroll
    def "should scan every k of a fixed array: k=#k -> #result"() {
        expect:
        solution.findKthLargest([4, 1, 8, 3] as int[], k) == result

        where:
        k || result
        1 || 8
        2 || 4
        3 || 3
        4 || 1
    }

    @Unroll
    def "should reject non-positive k=#k"() {
        when:
        solution.findKthLargest([1, 2, 3] as int[], k)

        then:
        thrown(IllegalArgumentException)

        where:
        k << [0, -1, Integer.MIN_VALUE]
    }

    @Unroll
    def "should match a brute-force reference on random arrays (seed #seed)"() {
        given:
        def rnd = new Random(seed)
        def nums = (1..size).collect { rnd.nextInt(21) - 10 }
        def k = rnd.nextInt(size) + 1
        def expected = nums.sort(false) { a, b -> b <=> a }[k - 1]

        expect:
        solution.findKthLargest(nums as int[], k) == expected

        where:
        seed << (1..25)
        size = 12
    }
}
