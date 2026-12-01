package easy

import common.TreeNode
import spock.lang.Specification
import spock.lang.Unroll

class BinaryTreePreorderTraversalSpec extends Specification {

    def solution = new BinaryTreePreorderTraversal()

    @Unroll
    def "#impl should return preorder #expected for tree #tree"() {
        expect:
        solution."$impl"(build(tree)) == expected

        where:
        [impl, testCase] << [IMPLS, CASES].combinations()
        tree = testCase[0]
        expected = testCase[1]
    }

    @Unroll
    def "#impl should walk the handmade tree in preorder"() {
        given:
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(6)))

        expect:
        solution."$impl"(root) == [1, 2, 4, 5, 3, 6]

        where:
        impl << IMPLS
    }

    @Unroll
    def "#impl should agree with recursion on random trees (seed #seed)"() {
        given:
        def rnd = new Random(seed)
        def values = (1..15).collect { rnd.nextInt(4) == 0 ? null : rnd.nextInt(100) }
        values[0] = rnd.nextInt(100)
        TreeNode root = TreeNode.of(values)

        expect:
        solution."$impl"(root) == solution.preorderTraversalRecursion(root)

        where:
        [impl, seed] << [IMPLS, (1..20)].combinations()
    }

    private static final List<String> IMPLS = ['preorderTraversal', 'preorderTraversalStack', 'preorderTraversalRecursion']

    // [tree, expected]
    private static final List<List> CASES = [
            // пустое дерево и один узел
            [[], []],
            [[1], [1]],
            // полное дерево: корень, весь левый бок, потом весь правый
            [[1, 2, 3], [1, 2, 3]],
            [[1, 2, 3, 4, 5, 6, 7], [1, 2, 4, 5, 3, 6, 7]],
            // только левый ребёнок у корня
            [[1, 2], [1, 2]],
            // только правый ребёнок у корня — тот же результат, что и выше!
            [[1, null, 2], [1, 2]],
            // вырожденное дерево-цепочка влево: 1 -> 2 -> 3 -> 4
            [[1, 2, null, 3, null, null, null, 4], [1, 2, 3, 4]],
            // вырожденное дерево-цепочка вправо: 1 -> 2 -> 3
            [[1, null, 2, null, null, null, 3], [1, 2, 3]],
            // классический пример с LeetCode: 1 -> right 2 -> left 3
            [[1, null, 2, null, null, 3], [1, 2, 3]],
            // дубликаты значений: preorder их не схлопывает
            [[1, 1, 1], [1, 1, 1]],
            // отрицательные значения
            [[-10, -3, 7, null, null, 0], [-10, -3, 7, 0]],
    ]

    def "handmade tree: порядок обхода по шагам — ставь breakpoint в traverse()"() {
        given: "        1        "
        and:   "       / \\      "
        and:   "      2   3      "
        and:   "     / \\   \\   "
        and:   "    4   5    6   "
        TreeNode root = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(6)))

        expect: "корень -> всё левое поддерево -> всё правое поддерево"
        solution.preorderTraversal(root) == [1, 2, 4, 5, 3, 6]
    }

    def "preorder отличается от inorder и postorder на одном и том же дереве"() {
        given:
        TreeNode root = TreeNode.of([1, 2, 3, 4, 5, 6, 7])

        expect: "preorder: узел, левое, правое"
        solution.preorderTraversal(root) == [1, 2, 4, 5, 3, 6, 7]

        and: "для сравнения — inorder был бы [4, 2, 5, 1, 6, 3, 7], postorder [4, 5, 2, 6, 7, 3, 1]"
        solution.preorderTraversal(root).first() == root.val
    }

    private static TreeNode build(List<Integer> values) {
        values.isEmpty() ? null : TreeNode.of(values)
    }
}
