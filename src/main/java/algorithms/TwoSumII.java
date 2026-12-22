package algorithms;

import java.util.Arrays;

class TwoSumII {
    // Time: O(n) - left and right together make at most n steps
    // Space: O(1) - only two pointers
    // The array is sorted, so if the sum is too big we move right to a smaller number,
    // if it is too small we move left to a bigger one
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length -1;

        while(left < right){
            int sum = numbers[left] + numbers[right];
            if(sum == target){
                return new int[] {left+1, right+1};
            }else if(sum > target){
                right--;
            }else{
                left++;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TwoSumII obj = new TwoSumII();
        System.out.println(Arrays.toString(obj.twoSum(new int[]{2, 7, 11, 15}, 9)));  // [1, 2]
        System.out.println(Arrays.toString(obj.twoSum(new int[]{2, 3, 4}, 6)));       // [1, 3]
        System.out.println(Arrays.toString(obj.twoSum(new int[]{-1, 0}, -1)));        // [1, 2]
    }
}
