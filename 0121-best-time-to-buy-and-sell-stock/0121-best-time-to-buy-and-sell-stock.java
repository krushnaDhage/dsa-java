class Solution {
    public int maxProfit(int[] prices) {
        int buy=Integer.MAX_VALUE;
        int sell=Integer.MIN_VALUE;
        int maxProfit=0;
        for(int i=0;i<prices.length;i++)
        {
            int profit = prices[i] - buy;
            maxProfit = Math.max(maxProfit, profit);
           
            buy=Math.min(prices[i],buy);
           
            sell=Math.max(prices[i],sell);
            
        }
        return maxProfit;

    }
}