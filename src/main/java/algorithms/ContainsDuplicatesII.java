package algorithms;

import java.util.HashSet;
import java.util.Set;

class ContainsDuplicatesII {
    // Time: O(n) - one pass, every element is added to and removed from the set once
    // Space: O(k) - the set (the sliding window) keeps at most k elements
    // The window holds the last k numbers, so if nums[i] is already in it,
    // the same number is not further than k indexes away
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n = nums.length;
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if (window.contains(nums[i])) return true;
            window.add(nums[i]);

            if(window.size() > k){
                window.remove(nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicatesII obj = new ContainsDuplicatesII();
        System.out.println(obj.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3));        // true
        System.out.println(obj.containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1));        // true
        System.out.println(obj.containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2));  // false
        System.out.println(obj.containsNearbyDuplicate(new int[]{1, 2, 2, 1}, 1));        // true
        System.out.println(obj.containsNearbyDuplicate(new int[]{1, 1}, 0));              // false
    }
}
