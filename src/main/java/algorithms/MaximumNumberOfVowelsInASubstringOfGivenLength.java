package algorithms;

import java.util.Set;

// Time complexity O(k + n) = O(n)
// Memory complexity O(1): the vowel set and counters don't grow with the input
public class MaximumNumberOfVowelsInASubstringOfGivenLength {
    public int maxVowels(String s, int k) {
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        int countVowel = 0;

        for (int i = 0; i < k; i++) {
            if (vowels.contains(s.charAt(i)))
                countVowel++;
        }
        int best = countVowel;

        for (int r = k; r < s.length(); r++) {
            if (vowels.contains(s.charAt(r))) countVowel++;
            if (vowels.contains(s.charAt(r - k))) countVowel--;
            best = Math.max(best, countVowel);
            if (best == k)
                return k;
        }
        return best;
    }

    public static void main(String[] args) {
        var solution = new MaximumNumberOfVowelsInASubstringOfGivenLength();

        System.out.println(solution.maxVowels("abciiidef", 3)); // 3
        System.out.println(solution.maxVowels("aeiou", 2));     // 2
        System.out.println(solution.maxVowels("leetcode", 3));  // 2
        System.out.println(solution.maxVowels("rhythms", 4));   // 0
    }
}
