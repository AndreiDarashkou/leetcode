package medium

import spock.lang.Specification
import spock.lang.Unroll

class UniquePathsSpec extends Specification {

    def solution = new UniquePaths()

    @Unroll
    def "should count #result paths on a #m x #n grid"() {
        expect:
        solution.uniquePaths(m, n) == result

        where:
        m | n || result
        // минимальная сетка: робот уже в финише, путь ровно один
        1 | 1 || 1
        // одна строка / один столбец: идти можно только прямо
        1 | 2 || 1
        2 | 1 || 1
        1 | 7 || 1
        7 | 1 || 1
        // примеры с LeetCode
        3 | 7 || 28
        3 | 2 || 3
        // квадратные сетки
        2 | 2 || 2
        3 | 3 || 6
        4 | 4 || 20
        10 | 10 || 48620
        // прямоугольные
        2 | 3 || 3
        7 | 3 || 28
        5 | 4 || 35
        6 | 9 || 1287
    }

    @Unroll
    def "should be symmetric: #m x #n equals #n x #m"() {
        expect: "поворот сетки не меняет число путей"
        solution.uniquePaths(m, n) == solution.uniquePaths(n, m)

        where:
        [m, n] << [(1..6), (1..6)].combinations()
    }

    @Unroll
    def "should match the binomial reference on #m x #n"() {
        expect: "число путей = C(m+n-2, m-1)"
        solution.uniquePaths(m, n) == binomial(m + n - 2, m - 1)

        where:
        [m, n] << [(1..8), (1..8)].combinations()
    }

    @Unroll
    def "should satisfy the recurrence: #m x #n = (#m-1) x #n + #m x (#n-1)"() {
        expect: "путь в правый нижний угол приходит либо сверху, либо слева"
        solution.uniquePaths(m, n) == solution.uniquePaths(m - 1, n) + solution.uniquePaths(m, n - 1)

        where:
        [m, n] << [(2..6), (2..6)].combinations()
    }

    def "should handle the largest input allowed by LeetCode constraints"() {
        expect: "ответ гарантированно влезает в int (<= 2 * 10^9)"
        solution.uniquePaths(23, 12) == 193536720
    }

    private static int binomial(int n, int k) {
        long r = 1
        for (int i = 1; i <= k; i++) {
            r = r * (n - k + i) / i
        }
        r as int
    }
}
