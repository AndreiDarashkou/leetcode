package easy

import common.TreeNode
import spock.lang.Specification
import spock.lang.Unroll

class SameTreeSpec extends Specification {

    def solution = new SameTree()

    @Unroll
    def "should return #same for p=#p and q=#q"() {
        expect:
        solution.isSameTree(build(p), build(q)) == same

        where:
        p                        | q                        | same
        // одинаковые
        [1]                      | [1]                      | true
        [1, 2, 3]                | [1, 2, 3]                | true
        [1, 2, 3, 4, 5, 6, 7]    | [1, 2, 3, 4, 5, 6, 7]    | true
        [1, null, 2, null, 3]    | [1, null, 2, null, 3]    | true
        // разные значения
        [1, 2, 3]                | [1, 2, 4]                | false
        [1, 2]                   | [2, 2]                   | false
        // одинаковые значения, разная структура: 2 слева vs 2 справа
        [1, 2]                   | [1, null, 2]             | false
        // одно дерево — префикс другого
        [1, 2, 3]                | [1, 2]                   | false
        // разница спрятана глубоко в левом поддереве
        [1, 2, 3, 4, 5, 6, 7]    | [1, 2, 3, 4, 9, 6, 7]    | false
        // пустые деревья
        []                       | []                       | true
        []                       | [1]                      | false
        [1]                      | []                       | false
    }

    def "handmade tree: как обойти дерево вручную — ставь breakpoint здесь"() {
        given: "     1              1"
        and:   "    / \\            / \\"
        and:   "   2   3          2   3"
        and:   "  /                    \\"
        and:   " 4                      4"
        TreeNode p = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), null),
                new TreeNode(3))
        TreeNode q = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, null, new TreeNode(4)))

        expect:
        !solution.isSameTree(p, q)
    }

    def "handmade tree: полностью идентичные деревья"() {
        given:
        TreeNode p = TreeNode.of([1, 2, 3, null, 4, null, 5])
        TreeNode q = TreeNode.of([1, 2, 3, null, 4, null, 5])

        expect: "TreeNode.equals уже умеет сравнивать рекурсивно — эталон для проверки"
        p == q

        and:
        solution.isSameTree(p, q)
    }

    private static TreeNode build(List<Integer> values) {
        values.isEmpty() ? null : TreeNode.of(values)
    }
}
