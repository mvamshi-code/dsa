package org.java.com.arrays_medium_2;

import java.util.Arrays;

//Dutch national flag algo
public class Sort_array_0s_1s_2s {
    public static void main(String[] args) {
        int[] arr = {2, 0, 2, 1, 1, 0};
        for(int i=0; i<arr.length; i++){
            for(int j=i;j<arr.length; j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
