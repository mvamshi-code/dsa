package org.java.com.arrays;

import java.util.Arrays;

public class Reversal_algorithm {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        int k=3;
        int len=arr.length;
        int start=0;
        int end=k;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end-1];
            arr[end-1]=temp;
            start++;
            end--;
        }

        System.out.println(Arrays.toString(arr));


        while(k<len){
            int temp=arr[k];
            arr[k]=arr[len-1];
            arr[len-1]=temp;

            k++;
            len--;
        }
        System.out.println(Arrays.toString(arr));

        int c=0;
        int d=arr.length-1;
        while(c<d){
            int temp=arr[c];
            arr[c]=arr[d];
            arr[d]=temp;
            c++;
            d--;
        }

        System.out.println(Arrays.toString(arr));

    }
}
