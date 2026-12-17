class Solution {
    public int maxProfit(int[] prices) {
        int result = 0;
        int minPrice = prices[0];
        for(int i=1;i<prices.length;i++) {
            minPrice = Math.min(minPrice, prices[i]);
            result = Math.max(result, prices[i] - minPrice);
        }

        return result;
    }
}
