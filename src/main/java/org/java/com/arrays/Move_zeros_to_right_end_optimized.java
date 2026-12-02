package org.java.com.arrays;

import java.util.Arrays;

public class Move_zeros_to_right_end_optimized {
    public static void main(String[] args) {
        int[] arr={0,2,0,1,12};
        int j=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]!=0){
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
