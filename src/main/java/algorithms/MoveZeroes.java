package algorithms;

import java.util.Arrays;

class MoveZeroes {
    // Time: O(n) - one pass, r goes through the array once
    // Space: O(1) - the array is changed in place, no extra memory
    // l is the place for the next non-zero number, r reads the array, so l <= r always
    public void moveZeroes(int[] nums) {
        int l = 0;
        int r = 0;
        while(l < nums.length && r < nums.length){
            if(nums[r] != 0){
                int tmp = nums[l];
                nums[l] = nums[r];
                nums[r] = tmp;
                l++;
            }
            r++;
        }
    }

    public static void main(String[] args) {
        MoveZeroes obj = new MoveZeroes();
        int[][] tests = {{0, 1, 0, 3, 12}, {0, 0, 1}, {0}, {1, 2, 3}, {}};
        for (int[] nums : tests) {
            obj.moveZeroes(nums);
            System.out.println(Arrays.toString(nums));
        }
    }
}
