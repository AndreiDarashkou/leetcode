package medium;

import java.util.ArrayList;
import java.util.List;

public class NumMatchingSubseq {

    public int numMatchingSubseq(String s, String[] words) {

        char[] chars = s.toCharArray();
        List<Integer>[] characters = new List[26];
        for (int i = 0; i < 26; i++) {
            characters[i] = new ArrayList<>();
        }
        for (int i = 0; i < chars.length; i++) {
            characters[(int) chars[i] - (int) 'a'].add(i);
        }

        int result = 0;
        boolean skipWord;
        for (String word : words) {
            if (word.length() > s.length()) {
                continue;
            }
            skipWord = false;
            int pointerInS = 0;
            for (int wIndex = 0; wIndex < word.length(); wIndex++) {
                List<Integer> positions = characters[(int) word.charAt(wIndex) - (int) 'a'];
                if (positions == null) {
                    skipWord = true;
                    break;
                }
                pointerInS = findCharPositionInS(positions, pointerInS);
                if (pointerInS == -1) {
                    skipWord = true;
                    break;
                }
                pointerInS++;
            }

            if (!skipWord) {
                result++;
            }
        }
        return result;
    }

    private int findCharPositionInS(List<Integer> positions, int pointer) {
        int lo = 0;
        int hi = positions.size();
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (positions.get(mid) < pointer) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo == positions.size() ? -1 : positions.get(lo);
    }

    //too slow
    public int numMatchingSubseqSlow(String s, String[] words) {
        int result = 0;
        char[] chars = s.toCharArray();
        for (String word : words) {
            if (word.length() > s.length()) {
                continue;
            }
            int wordCharIndex = 0;
            char wordChar = word.charAt(wordCharIndex);

            for (char ch : chars) {
                if (wordChar == ch) {
                    wordCharIndex += 1;
                    if (wordCharIndex == word.length()) {
                        result++;
                        break;
                    }
                    wordChar = word.charAt(wordCharIndex);
                }
            }
        }
        return result;
    }

}
