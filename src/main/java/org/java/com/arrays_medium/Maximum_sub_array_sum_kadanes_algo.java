package org.java.com.arrays_medium;

public class Maximum_sub_array_sum_kadanes_algo {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int maxSum=Integer.MIN_VALUE;
        int currentSum=arr[0];

        for(int i=1; i<arr.length; i++){
            currentSum=Math.max(arr[i],currentSum+arr[i]);
            maxSum=Math.max(currentSum, maxSum);
        }
        System.out.println(maxSum);
    }
}
