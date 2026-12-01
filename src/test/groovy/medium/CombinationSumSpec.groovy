package medium

import spock.lang.Specification
import spock.lang.Unroll

class CombinationSumSpec extends Specification {

    def solution = new CombinationSum()

    @Unroll
    def "should find #expected for candidates #candidates and target #target"() {
        expect: "порядок комбинаций и чисел внутри не важен"
        normalize(solution.combinationSum(candidates as int[], target)) == normalize(expected)

        where:
        candidates       | target || expected
        // примеры с LeetCode
        [2, 3, 6, 7]     | 7      || [[2, 2, 3], [7]]
        [2, 3, 5]        | 8      || [[2, 2, 2, 2], [2, 3, 3], [3, 5]]
        [2]              | 1      || []
        // один кандидат
        [1]              | 1      || [[1]]
        [1]              | 3      || [[1, 1, 1]]
        [7]              | 7      || [[7]]
        [3]              | 7      || []
        // одно число можно брать сколько угодно раз
        [1, 2]           | 4      || [[1, 1, 1, 1], [1, 1, 2], [2, 2]]
        // порядок кандидатов не важен
        [7, 6, 3, 2]     | 7      || [[2, 2, 3], [7]]
        // все кандидаты больше target
        [5, 6, 7]        | 4      || []
        // пустой массив
        []               | 3      || []
    }

    @Unroll
    def "should not return duplicate combinations for #candidates -> #target"() {
        when:
        def result = solution.combinationSum(candidates as int[], target)

        then: "[2,3] и [3,2] -- одна и та же комбинация"
        def sorted = result.collect { it.sort(false) }
        sorted.size() == sorted.toSet().size()

        where:
        candidates          | target
        [2, 3, 6, 7]        | 7
        [2, 3, 5]           | 8
        [1, 2, 3]           | 6
        [2, 4, 6, 8]        | 16
    }

    @Unroll
    def "should match a brute-force reference on random data (seed #seed)"() {
        given:
        def rnd = new Random(seed)
        def candidates = ((2..12) as List).shuffled(rnd).take(1 + rnd.nextInt(4))
        def target = 1 + rnd.nextInt(20)

        expect:
        normalize(solution.combinationSum(candidates as int[], target)) == reference(candidates, target)

        where:
        seed << (1..30)
    }

    def "every returned combination should sum to target and use only candidates"() {
        given:
        def candidates = [2, 3, 5, 7]
        def target = 15

        when:
        def result = solution.combinationSum(candidates as int[], target)

        then:
        !result.isEmpty()
        result.every { it.sum() == target }
        result.every { candidates.containsAll(it) }
    }

    private static Set<List<Integer>> normalize(List<List<Integer>> combinations) {
        combinations.collect { it.sort(false) }.toSet()
    }

    private static Set<List<Integer>> reference(List<Integer> candidates, int target) {
        Set<List<Integer>> result = []
        go(candidates.sort(false), target, 0, [], result)
        result
    }

    private static void go(List<Integer> c, int target, int start, List<Integer> current, Set<List<Integer>> result) {
        if (target == 0) {
            result << new ArrayList<>(current)
            return
        }
        for (int i = start; i < c.size(); i++) {
            if (c[i] > target) break
            current << c[i]
            go(c, target - c[i], i, current, result)
            current.removeLast()
        }
    }
}
