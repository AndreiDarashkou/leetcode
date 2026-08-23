package medium

import spock.lang.Specification
import spock.lang.Unroll

class GroupAnagramsSpec extends Specification {

    @Unroll
    def "should group #strs into #result by sorted key"() {
        expect:
        GroupAnagrams.groupAnagrams(strs as String[]) as Set == result as Set
        GroupAnagrams.groupAnagrams2(strs as String[]) as Set == result as Set
        where:
        strs                                       || result
        ["eat", "tea", "tan", "ate", "nat", "bat"] || [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
        ["abc", "bca", "cab"]                      || [["abc", "bca", "cab"]]
        ["abc", "def", "ghi"]                      || [["abc"], ["def"], ["ghi"]]
        ["ab", "ab"]                               || [["ab", "ab"]]
        ["a", "aa", "aaa"]                         || [["a"], ["aa"], ["aaa"]]
        ["ddddddddddg", "dgggggggggg"]             || [["ddddddddddg"], ["dgggggggggg"]]
        ["abcd", "dcba", "abce"]                   || [["abcd", "dcba"], ["abce"]]
        ["a"]                                      || [["a"]]
        [""]                                       || [[""]]
        ["", ""]                                   || [["", ""]]
        ["", "a"]                                  || [[""], ["a"]]
        []                                         || []
    }
}
