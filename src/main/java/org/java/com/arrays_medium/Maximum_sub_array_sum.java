package org.java.com.arrays_medium;

public class Maximum_sub_array_sum {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum=Integer.MIN_VALUE;

        for(int i=0; i< arr.length; i++){
            int sum=0;
            for(int j=i; j<arr.length; j++){
                sum+=arr[j];
                maxSum=Math.max(maxSum,sum);
            }

        }


        System.out.println(maxSum);

    }
}
