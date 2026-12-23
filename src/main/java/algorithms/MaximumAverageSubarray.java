package algorithms;

class MaximumAverageSubarray {
    // Time: O(n) - fixed size sliding window, one pass
    // Space: O(1)
    // k is constant, so the window with the largest sum has the largest average:
    // compare integer sums and divide only once at the end
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        int n = nums.length;

        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        int maxSum = sum;

        for (int i = k; i < n; i++) {
            sum += nums[i] - nums[i - k];
            maxSum = Integer.max(maxSum, sum);
        }
        return (double) maxSum / k;
    }

    public static void main(String[] args) {
        MaximumAverageSubarray obj = new MaximumAverageSubarray();
        System.out.println(obj.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4)); // 12.75
        System.out.println(obj.findMaxAverage(new int[]{5}, 1));                    // 5.0
        System.out.println(obj.findMaxAverage(new int[]{-5, -2, -8}, 2));           // -3.5
    }
}
