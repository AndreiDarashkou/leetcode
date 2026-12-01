package medium

import spock.lang.Specification
import spock.lang.Unroll

class NumMatchingSubseqSpec extends Specification {

    def solution = new NumMatchingSubseq()

    @Unroll
    def "#impl should count #expected of #words in '#s'"() {
        expect:
        solution."$impl"(s, words as String[]) == expected

        where:
        [impl, testCase] << [IMPLS, CASES].combinations()
        s = testCase[0]
        words = testCase[1]
        expected = testCase[2]
    }

    @Unroll
    def "#impl should not let one character of s cover two of a word: '#s' + #words -> #expected"() {
        expect: "указатель в s обязан сдвигаться строго вправо после каждого совпадения"
        solution."$impl"(s, words as String[]) == expected

        where:
        [impl, testCase] << [IMPLS, REPEATED_CHAR_CASES].combinations()
        s = testCase[0]
        words = testCase[1]
        expected = testCase[2]
    }

    @Unroll
    def "#impl should match a brute-force reference on random data (seed #seed)"() {
        given: "маленький алфавит -> много повторов, как в реальных тестах LeetCode"
        def rnd = new Random(seed)
        def alphabet = ('a'..'d')
        def s = (1..14).collect { alphabet[rnd.nextInt(alphabet.size())] }.join()
        def words = (1..10).collect {
            (1..(1 + rnd.nextInt(4))).collect { alphabet[rnd.nextInt(alphabet.size())] }.join()
        }
        def expected = words.count { isSubsequence(it, s) }

        expect:
        solution."$impl"(s, words as String[]) == expected

        where:
        [impl, seed] << [IMPLS, (1..20)].combinations()
    }

    @Unroll
    def "#impl should count every duplicate word separately"() {
        expect: "words может содержать повторы, каждый считается отдельно"
        solution."$impl"('abc', ['ab', 'ab', 'ab', 'ac', 'ac'] as String[]) == 5

        where:
        impl << IMPLS
    }

    @Unroll
    def "#impl should count nothing when no word fits"() {
        expect:
        solution."$impl"('abcde', ['f', 'zz', 'edcba', 'abcdef'] as String[]) == 0

        where:
        impl << IMPLS
    }

    private static final List<String> IMPLS = ['numMatchingSubseq', 'numMatchingSubseqSlow']

    // [s, words, expected]
    private static final List<List> CASES = [
            // примеры с LeetCode
            ['abcde', ['a', 'bb', 'acd', 'ace'], 3],
            ['dsahjpjauf', ['ahjpjau', 'ja', 'ahbwzgqnuk', 'tnmlanowax'], 2],
            // слово целиком совпадает с s
            ['abc', ['abc'], 1],
            // слово длиннее s -- заведомо не подпоследовательность
            ['abc', ['abcd'], 0],
            ['aaa', ['aaa', 'aaaa'], 1],
            // символов вообще нет в s
            ['abc', ['x', 'yz'], 0],
            // минимальный вход
            ['a', ['a'], 1],
            ['a', ['b'], 0],
            // порядок важен: 'ea' не подпоследовательность 'abcde'
            ['abcde', ['e', 'ae', 'ea'], 2],
            // пустой массив слов
            ['abcde', [], 0],
    ]

    // повторяющиеся символы -- здесь ломается жадный указатель
    private static final List<List> REPEATED_CHAR_CASES = [
            ['ab', ['aa'], 0],
            ['aab', ['aa'], 1],
            ['aab', ['aa', 'ab', 'ba', 'bb'], 2],
            ['bbaa', ['ab', 'ba', 'aa', 'bb'], 3],
            ['abcde', ['bb', 'cc', 'dd'], 0],
            ['abab', ['aaa', 'aab', 'aba', 'bab'], 3],
    ]

    private static boolean isSubsequence(String word, String s) {
        int i = 0
        for (char ch : s.toCharArray()) {
            if (i < word.length() && word.charAt(i) == ch) {
                i++
            }
        }
        i == word.length()
    }
}
