package medium


import spock.lang.Specification
import spock.lang.Unroll

class LRUCacheSpec extends Specification {

    def "should return -1 for a key that was never put"() {
        given:
        def cache = new LRUCache3(2)

        expect:
        cache.get(1) == -1

        when:
        cache.put(1, 1)

        then:
        cache.get(1) == 1
        cache.get(2) == -1
    }

    @Unroll
    def "should store and return #count entries within capacity #capacity"() {
        given:
        def cache = new LRUCache3(capacity)

        when:
        (1..count).each { cache.put(it, it * 10) }

        then:
        (1..count).every { cache.get(it) == it * 10 }

        where:
        capacity | count
        1        | 1
        2        | 2
        3        | 3
        10       | 10
    }

    def "should follow the scenario from the task description"() {
        given:
        def cache = new LRUCache3(2)

        when:
        cache.put(1, 1)
        cache.put(2, 2)

        then:
        cache.get(1) == 1

        when: "key 3 evicts key 2 as the least recently used one"
        cache.put(3, 3)

        then:
        cache.get(2) == -1

        when: "key 4 evicts key 1"
        cache.put(4, 4)

        then:
        cache.get(1) == -1
        cache.get(3) == 3
        cache.get(4) == 4
    }

    def "should evict the least recently used entry when capacity is exceeded"() {
        given:
        def cache = new LRUCache3(3)

        when:
        cache.put(1, 1)
        cache.put(2, 2)
        cache.put(3, 3)
        cache.put(4, 4)

        then:
        cache.get(1) == -1
        cache.get(2) == 2
        cache.get(3) == 3
        cache.get(4) == 4
    }

    def "should refresh an entry on get so it survives the next eviction"() {
        given:
        def cache = new LRUCache3(3)
        cache.put(1, 1)
        cache.put(2, 2)
        cache.put(3, 3)

        when: "get refreshes key 1, so key 2 becomes the least recently used one"
        def refreshed = cache.get(1)
        cache.put(4, 4)

        then:
        refreshed == 1
        cache.get(2) == -1
        cache.get(1) == 1
        cache.get(3) == 3
        cache.get(4) == 4
    }

    def "should overwrite the value on put for an existing key"() {
        given:
        def cache = new LRUCache3(2)

        when:
        cache.put(1, 1)
        cache.put(1, 10)

        then:
        cache.get(1) == 10
    }

    def "should refresh an entry on put for an existing key"() {
        given:
        def cache = new LRUCache3(2)

        when: "put on key 1 makes it the most recently used one, so key 2 stays the least recently used"
        cache.put(1, 1)
        cache.put(2, 2)
        cache.put(1, 10)
        cache.put(3, 3)

        then:
        cache.get(2) == -1
        cache.get(1) == 10
        cache.get(3) == 3
    }

    def "should survive the failing LeetCode testcase with put on an existing key"() {
        given:
        def cache = new LRUCache3(2)

        when: "put(2, 3) should make key 2 the most recently used one, so put(4, 1) evicts key 1"
        cache.put(2, 1)
        cache.put(1, 1)
        cache.put(2, 3)
        cache.put(4, 1)

        then:
        cache.get(1) == -1
        cache.get(2) == 3
    }

    def "should keep only the most recent entry for capacity 1"() {
        given:
        def cache = new LRUCache3(1)

        when:
        cache.put(1, 1)
        cache.put(2, 2)

        then:
        cache.get(1) == -1
        cache.get(2) == 2
    }

    @Unroll
    def "should keep at most #capacity entries after #total sequential puts"() {
        given:
        def cache = new LRUCache3(capacity)

        when:
        (1..total).each { cache.put(it, it * 10) }

        then: "exactly the last capacity keys survive"
        (1..total).count { cache.get(it) != -1 } == capacity
        ((total - capacity + 1)..total).every { cache.get(it) == it * 10 }

        where:
        capacity | total
        1        | 5
        2        | 5
        3        | 10
        5        | 5
    }
}
