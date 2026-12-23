package algorithms;

class BestTimeToBuyAndSellStock {
    // Time: O(n) - one pass instead of checking every pair, which is O(n^2)
    // Space: O(1)
    // l is the cheapest day so far, r is the day we sell
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int l = 0;
        int best = 0;
        for (int r = 0; r < n; r++) {
            if (prices[r] < prices[l]) {
                l = r;
                continue;
            }
            best = Integer.max(best, prices[r] - prices[l]);
        }
        return best;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStock obj = new BestTimeToBuyAndSellStock();
        System.out.println(obj.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // 5
        System.out.println(obj.maxProfit(new int[]{7, 6, 4, 3, 1}));    // 0
        System.out.println(obj.maxProfit(new int[]{}));                 // 0
    }
}
