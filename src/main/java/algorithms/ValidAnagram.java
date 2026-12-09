package algorithms;

import java.util.HashMap;
import java.util.Map;

class ValidAnagram {
    // Time: O(n) - one pass over each string, HashMap lookup and insert are O(1) on average
    // Space: O(k) - k is the number of different characters in s
    // Sorting both strings would be O(n log n), but HashMap works for any characters,
    // not only for 'a'-'z' as int[26] does
    public boolean isAnagram(String s, String t) {
        // strings with different lengths can't be anagrams
        if (s.length() != t.length()) return false;

        Map<Character, Integer> map = new HashMap<>(); // character -> how many times it is in s

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : t.toCharArray()) {
            // t has a character that s doesn't have, or has it more times
            if (!map.containsKey(c) || map.get(c) == 0) return false;
            map.put(c, map.get(c) - 1);
        }
        // lengths are equal and no counter went below zero, so all counters are zero
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram obj = new ValidAnagram();
        System.out.println(obj.isAnagram("anagram", "nagaram")); // true
        System.out.println(obj.isAnagram("rat", "car"));         // false
        System.out.println(obj.isAnagram("ab", "a"));            // false
        System.out.println(obj.isAnagram("aab", "aba"));         // true
    }
}
