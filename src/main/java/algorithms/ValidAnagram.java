package algorithms;

import java.util.HashMap;
import java.util.Map;

class ValidAnagram {
    // Time: O(n) - one pass over each string, HashMap lookup and insert are O(1) on average
    // Space: O(k) - k is the number of different characters in s
    // Sorting both strings would be O(n log n), but HashMap works for any characters,
    // not only for 'a'-'z' as int[26] does
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();

        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        for (char c : sChar) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : tChar) {
            if (map.containsKey(c) && map.get(c) > 0) {
                map.put(c, map.get(c) - 1);
            } else {
                return false;
            }
        }
        return true;
    }

    // Time: O(n)
    // Space: O(1) - the array always has 26 cells, but only works with lowercase a-z
    public boolean isAnagramArray(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26];

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        for (char c : t.toCharArray()) {
            count[c - 'a']--;
        }
        for (int i : count) {
            if (i != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidAnagram obj = new ValidAnagram();
        System.out.println(obj.isAnagram("anagram", "nagaram")); // true
        System.out.println(obj.isAnagram("rat", "car"));         // false
        System.out.println(obj.isAnagram("ab", "a"));            // false
        System.out.println(obj.isAnagram("aab", "aba"));         // true
        System.out.println(obj.isAnagramArray("anagram", "nagaram")); // true
        System.out.println(obj.isAnagramArray("rat", "car"));         // false
    }
}
