package medium

import spock.lang.Specification
import spock.lang.Unroll

class StockPriceSpec extends Specification {

    def stock = new StockPrice()

    def "should follow the scenario from the task description"() {
        when:
        stock.update(1, 10)
        stock.update(2, 5)

        then:
        stock.current() == 5
        stock.maximum() == 10

        when: "исправление цены в момент 1"
        stock.update(1, 3)

        then:
        stock.maximum() == 5

        when:
        stock.update(4, 2)

        then:
        stock.minimum() == 2
    }

    def "should return the single price for current, maximum and minimum"() {
        when:
        stock.update(1, 42)

        then:
        stock.current() == 42
        stock.maximum() == 42
        stock.minimum() == 42
    }

    def "current should be the price at the latest timestamp even if updates come out of order"() {
        when:
        stock.update(5, 50)
        stock.update(1, 10)
        stock.update(3, 30)

        then:
        stock.current() == 50
        stock.maximum() == 50
        stock.minimum() == 10
    }

    def "correcting the latest timestamp should change current"() {
        when:
        stock.update(1, 10)
        stock.update(2, 20)
        stock.update(2, 15)

        then:
        stock.current() == 15
        stock.maximum() == 15
    }

    def "a corrected price should no longer count as maximum or minimum"() {
        when:
        stock.update(1, 100)
        stock.update(2, 1)
        stock.update(3, 50)
        stock.update(1, 40)
        stock.update(2, 60)

        then:
        stock.maximum() == 60
        stock.minimum() == 40
    }

    def "the same price at several timestamps should survive correction of one of them"() {
        when: "цена 10 встречается дважды -- после исправления одной остаётся вторая"
        stock.update(1, 10)
        stock.update(2, 10)
        stock.update(3, 20)
        stock.update(1, 30)

        then:
        stock.minimum() == 10
        stock.maximum() == 30

        when: "исправили и вторую 10"
        stock.update(2, 25)

        then:
        stock.minimum() == 20
    }

    def "updating a timestamp with the same price should not break counters"() {
        when:
        stock.update(1, 10)
        stock.update(1, 10)
        stock.update(2, 20)
        stock.update(1, 30)

        then:
        stock.minimum() == 20
        stock.maximum() == 30
    }

    @Unroll
    def "should match a reference model on random operations (seed #seed)"() {
        given:
        def rnd = new Random(seed)
        Map<Integer, Integer> model = [:]

        expect:
        (1..200).every {
            int ts = 1 + rnd.nextInt(15)
            int price = 1 + rnd.nextInt(20)
            stock.update(ts, price)
            model[ts] = price
            stock.current() == model[model.keySet().max()] &&
                    stock.maximum() == model.values().max() &&
                    stock.minimum() == model.values().min()
        }

        where:
        seed << (1..20)
    }
}
