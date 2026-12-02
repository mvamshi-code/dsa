package org.java.com.arrays_medium;

public class Longest_subarray_with_sum_k_opt {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1, 1};
        int maxLength=0;
        int left=0;
        int sum=0;
        int k=3;
        int length;

        for(int right=0; right<arr.length; right++){
            // Add current element
            sum=sum+arr[right];

            // Shrink window while sum > k
            while(sum>k){
                sum=sum-arr[left];
                left++;
            }

            // If sum == k, update maxLength
            if(sum==k){
                length=right-left+1;

                if(length>maxLength){
                    maxLength=length;
                }
            }
        }
        System.out.println(maxLength);
    }
}
