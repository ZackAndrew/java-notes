package algorithms;

import java.util.HashSet;
import java.util.Set;

// Time complexity O(n): both pointers only move forward
// Memory complexity O(k), k = number of distinct characters
public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        int best = 0;
        Set<Character> window = new HashSet<>();
        int r = 0;

        for (int l = 0; l < s.length(); l++) {
            while (r < s.length() && !window.contains(s.charAt(r))) {
                window.add(s.charAt(r));
                r++;
            }
            best = Math.max(best, window.size());
            window.remove(s.charAt(l));
        }
        return best;
    }

    public static void main(String[] args) {
        var solution = new LongestSubstringWithoutRepeatingCharacters();

        System.out.println(solution.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(solution.lengthOfLongestSubstring("dvdf"));     // 3
        System.out.println(solution.lengthOfLongestSubstring("abcad"));    // 4
        System.out.println(solution.lengthOfLongestSubstring(""));         // 0
    }
}
