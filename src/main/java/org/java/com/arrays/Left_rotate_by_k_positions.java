package org.java.com.arrays;

import java.util.Arrays;

public class Left_rotate_by_k_positions {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k=3;
        k=k%arr.length;

        int[] arr_temp=new int[k];
        System.arraycopy(arr, 0, arr_temp, 0, k);

        for(int i=k; i<arr.length;i++){
            arr[i-k]=arr[i];
        }

        for(int i=0; i<arr_temp.length;i++){
            arr[arr.length-k+i]=arr_temp[i];
        }

        System.out.println(Arrays.toString(arr));
    }
}
