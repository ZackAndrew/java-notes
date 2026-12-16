package algorithms;

import java.util.HashMap;
import java.util.Map;

class FirstUniqueCharacter {
    // Time: O(n) - two passes over the string
    // Space: O(k) - k is the number of different characters, works with any characters
    // The map stores only frequencies. The order of keys in HashMap is not guaranteed,
    // so the second loop goes through the string by index to find the first unique character.
    public int firstUniqChar(String s) {
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) return i;
        }
        return -1;
    }

    // Time: O(n)
    // Space: O(1) - the array always has 26 cells, but only works with lowercase a-z
    public int firstUniqCharArray(String s) {
        int[] count = new int[26];

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        FirstUniqueCharacter obj = new FirstUniqueCharacter();
        System.out.println(obj.firstUniqChar("leetcode"));
        System.out.println(obj.firstUniqChar("aabb"));
        System.out.println(obj.firstUniqCharArray("loveleetcode"));
        System.out.println(obj.firstUniqCharArray("aabb"));
    }
}
