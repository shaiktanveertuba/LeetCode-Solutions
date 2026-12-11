class Solution {
    public int maxProfit(int[] prices) {
        int buyprice = prices[0]; //buysprice should be less
        int profit = 0;
        for(int price : prices){
            buyprice=Math.min(buyprice,price);
            profit = Math.max(profit, price-buyprice);
        }
        return profit;
    }
}