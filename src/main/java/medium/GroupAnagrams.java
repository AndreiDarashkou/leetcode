package medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * https://leetcode.com/problems/group-anagrams/
 */
class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> map = new HashMap<>();

        for (String str : strs) {
            List<Integer> key = frequencyList(str);
            if (map.containsKey(key)) {
                map.get(key).add(str);
            } else {
                List<String> anagrams = new ArrayList<>();
                anagrams.add(str);
                map.put(key, anagrams);
            }
        }
        return map.values().stream().toList();
    }

    private static List<Integer> frequencyList(String s) {
        List<Integer> frequencyList = new ArrayList<>(26);
        for (int i = 0; i < 26; i++) {
            frequencyList.add(0);
        }

        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            frequencyList.set(index, frequencyList.get(index) + 1);
        }

        return frequencyList;
    }

    public static List<List<String>> groupAnagrams2(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            String key = freqString(str);
            if (map.containsKey(key)) {
                map.get(key).add(str);
            } else {
                List<String> anagrams = new ArrayList<>();
                anagrams.add(str);
                map.put(key, anagrams);
            }
        }
        System.out.println(map);
        return map.values().stream().toList();
    }

    private static String freqString(String s) {
        char[] freq = new char[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        return String.valueOf(freq);
    }
}
