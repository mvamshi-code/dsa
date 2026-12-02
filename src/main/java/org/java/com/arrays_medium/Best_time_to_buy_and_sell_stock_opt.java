package org.java.com.arrays_medium;

public class Best_time_to_buy_and_sell_stock_opt {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int minPrice=prices[0];
        int maxProfit=0;

        for(int i=0; i<prices.length;i++){
            int profit=prices[i]-minPrice;
            minPrice=Math.min(minPrice,prices[i]);
            maxProfit=Math.max(profit,maxProfit);

        }
        System.out.println(maxProfit);
    }
}
