package org.java.com.arrays;

import java.util.Arrays;

public class Left_rotate_by_one_place_optimized {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int j=arr[0];
        for(int i=1; i<arr.length; i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=j;
        System.out.println(Arrays.toString(arr));
    }
}
