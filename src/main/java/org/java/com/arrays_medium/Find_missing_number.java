package org.java.com.arrays_medium;

public class Find_missing_number {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int k=5;
        int sum=0;
        int totalSum=0;
        for(int i=0; i<arr.length; i++){
            sum=sum+arr[i];
        }

        for(int i=1; i<=k;i++){
            totalSum=totalSum+i;
        }

        int num=totalSum-sum;
        System.out.println(num);
    }
}
