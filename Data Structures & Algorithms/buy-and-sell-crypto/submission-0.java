class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int i=0;
        int j=i+1;
        while(i<j && j<prices.length){
            if(prices[i] < prices[j]){
                profit = Math.max(profit, prices[j] - prices[i]);
                j++;
            }else{
                i=j;
                j++;
            }
        }
        return profit;
    }
}
