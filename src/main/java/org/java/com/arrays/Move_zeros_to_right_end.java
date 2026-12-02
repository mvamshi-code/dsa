package org.java.com.arrays;

import java.util.Arrays;

public class Move_zeros_to_right_end {
    public static void main(String[] args) {
        int[] arr={0,2,0,1,12};
        int start=0;
        int end=arr.length-1;
        int count_zeros=0;

        for(int i=0; i<arr.length;i++) {
            if (arr[i] == 0) {
                count_zeros++;
            }
        }
        for(int i=0; i<count_zeros;i++){
            for(int j=0; j<arr.length-1; j++){
                if(arr[j]==0 && arr[j+1]!=0){
                    arr[j]=arr[j+1];
                    arr[j+1]=0;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
