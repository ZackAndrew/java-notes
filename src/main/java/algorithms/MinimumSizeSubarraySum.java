package algorithms;

class MinimumSizeSubarraySum {
    // Time: O(n) - r goes through the array once, l only moves forward,
    // so every element enters and leaves the window at most once
    // Space: O(1) - only a few variables
    // Dynamic sliding window: the window nums[l..r] grows with r and shrinks with l
    // while its sum is big enough. It works only if all numbers are positive
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int best = Integer.MAX_VALUE;
        int sum = 0;
        int l = 0;
        
        for(int r = 0; r < n; r++){
            sum += nums[r];

            while(sum >= target){
                best = Integer.min(best, r - l + 1);
                sum -= nums[l];
                l++;
            }
        }
        if(best > n)return 0;
        return best;
    }

    public static void main(String[] args) {
        MinimumSizeSubarraySum obj = new MinimumSizeSubarraySum();
        System.out.println(obj.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}));  // 2
        System.out.println(obj.minSubArrayLen(4, new int[]{1, 4, 4}));           // 1
        System.out.println(obj.minSubArrayLen(11, new int[]{1, 1, 1, 1, 1}));    // 0
        System.out.println(obj.minSubArrayLen(5, new int[]{5}));                 // 1
        System.out.println(obj.minSubArrayLen(4, new int[]{1, 4}));              // 1
    }
}
