package org.java.com.arrays_medium;

public class Best_time_to_buy_and_sell_stock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};

        int maxSum=Integer.MIN_VALUE;

        for(int i=0;i<prices.length-1;i++){
            for(int j=i+1;j<prices.length;j++){
                int sum=prices[j]-prices[i];
                maxSum= Math.max(maxSum,sum);
            }
        }
        System.out.println(maxSum);
    }
}
