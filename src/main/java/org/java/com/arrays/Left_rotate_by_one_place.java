package org.java.com.arrays;

import java.util.Arrays;

public class Left_rotate_by_one_place {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        for(int i=0; i<arr.length-1;i++){
            int temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }

}
