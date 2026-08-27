package medium

import medium.TimeBasedKeyValueStore.TimeMap
import spock.lang.Specification
import spock.lang.Unroll

class TimeBasedKeyValueStoreSpec extends Specification {

    def "should return an empty string for a key that was never set"() {
        given:
        def map = new TimeMap()

        expect:
        map.get("foo", 1) == ""
    }

    def "should return an empty string when the timestamp is earlier than any set value"() {
        given:
        def map = new TimeMap()
        map.set("foo", "bar", 10)

        expect:
        map.get("foo", 9) == ""
    }

    def "should return the value stored at the exact timestamp"() {
        given:
        def map = new TimeMap()

        when:
        map.set("foo", "bar", 1)

        then:
        map.get("foo", 1) == "bar"
    }

    def "should return the latest value set at or before the requested timestamp"() {
        given:
        def map = new TimeMap()
        map.set("foo", "bar", 1)
        map.set("foo", "bar2", 4)

        expect:
        map.get("foo", timestamp) == expected

        where:
        timestamp | expected
        0         | ""
        1         | "bar"
        2         | "bar"
        3         | "bar"
        4         | "bar2"
        5         | "bar2"
        100       | "bar2"
    }

    def "should follow the scenario from the task description"() {
        given:
        def map = new TimeMap()

        when:
        map.set("foo", "bar", 1)

        then:
        map.get("foo", 1) == "bar"
        map.get("foo", 3) == "bar"

        when:
        map.set("foo", "bar2", 4)

        then:
        map.get("foo", 4) == "bar2"
        map.get("foo", 5) == "bar2"
    }

    def "should keep values of different keys independent"() {
        given:
        def map = new TimeMap()

        when:
        map.set("foo", "one", 1)
        map.set("bar", "two", 2)

        then:
        map.get("foo", 5) == "one"
        map.get("bar", 5) == "two"
        map.get("bar", 1) == ""
        map.get("baz", 5) == ""
    }

    def "should overwrite the value when the same key and timestamp are set twice"() {
        given:
        def map = new TimeMap()

        when:
        map.set("foo", "bar", 1)
        map.set("foo", "bar2", 1)

        then:
        map.get("foo", 1) == "bar2"
        map.get("foo", 2) == "bar2"
    }

    @Unroll
    def "should find the value for timestamp #timestamp among many stored timestamps"() {
        given: "values stored at even timestamps 2, 4, ... 200"
        def map = new TimeMap()
        (1..100).each { map.set("key", "v${it}".toString(), it * 2) }

        expect:
        map.get("key", timestamp) == expected

        where:
        timestamp | expected
        1         | ""
        2         | "v1"
        3         | "v1"
        99        | "v49"
        100       | "v50"
        199       | "v99"
        200       | "v100"
        1000      | "v100"
    }

    def "should handle the minimum and maximum timestamps allowed by the constraints"() {
        given:
        def map = new TimeMap()

        when:
        map.set("key", "first", 1)
        map.set("key", "last", 10 ** 7 as int)

        then:
        map.get("key", 1) == "first"
        map.get("key", (10 ** 7 as int) - 1) == "first"
        map.get("key", 10 ** 7 as int) == "last"
    }

    def "should handle an empty string as a value"() {
        given:
        def map = new TimeMap()

        when:
        map.set("foo", "", 1)

        then:
        map.get("foo", 1) == ""
        map.get("foo", 2) == ""
    }
}
