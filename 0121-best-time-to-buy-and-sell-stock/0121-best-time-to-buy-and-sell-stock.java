class Solution {
    public int maxProfit(int[] prices) {
        int buy=Integer.MAX_VALUE;
        int sell=Integer.MIN_VALUE;
        int maxProfit=0;
        for(int i=0;i<prices.length;i++)
        {
            int profit = prices[i] - buy;
            maxProfit = Math.max(maxProfit, profit);
            int cbuy=buy;
            buy=Math.min(prices[i],buy);
            if(cbuy>buy)
            {
                sell=0;
            }
            sell=Math.max(prices[i],sell);
            
        }
        return maxProfit;

    }
}