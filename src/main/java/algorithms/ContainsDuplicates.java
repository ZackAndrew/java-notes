package algorithms;

import java.util.HashSet;
import java.util.Set;

class ContainsDuplicates {
    // Time: O(n) on average - one pass, HashSet add is O(1) on average
    // Space: O(n) - if all numbers are unique, all of them are stored in the set
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int n : nums) {
            // add() returns false if the element is already in the set
            if (!set.add(n)) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicates obj = new ContainsDuplicates();
        System.out.println(obj.containsDuplicate(new int[]{1, 2, 3, 1}));
        System.out.println(obj.containsDuplicate(new int[]{1, 2, 3, 4}));
    }
}
