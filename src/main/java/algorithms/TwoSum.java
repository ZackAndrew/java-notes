package algorithms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class TwoSum {
    // Time: O(n) on average - one pass, HashMap lookup and insert are O(1) on average
    // Space: O(n) - in the worst case almost all numbers are stored in the map
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>(); // number -> its index

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) return new int[]{map.get(complement), i};
            map.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two numbers add up to " + target);
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 7, 11, 15};
        int target = 9;
        TwoSum ts = new TwoSum();
        int[] result = ts.twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    }
}
