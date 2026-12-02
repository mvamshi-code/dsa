package org.java.com.arrays_medium_2;

import java.util.Arrays;

public class Merge_two_sorted_arrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7, 9};
        int[] arr2 = {2, 4, 6, 8, 9, 10, 11};

        int[] result = new int[arr1.length+arr2.length];
        int k=0;
        int i=0;
        int j=0;

        while(i< arr1.length && j < arr2.length){
            if(arr1[i]<=arr2[j]){
                result[k]=arr1[i];
                i++;
            } else{
                result[k]=arr2[j];
                j++;
            }
            k++;
        }
        while(i<arr1.length){
            result[k]=arr1[i];
            i++;
            k++;
        }
        while(j<arr2.length){
            result[k]=arr2[j];
            j++;
            k++;
        }
        System.out.println(Arrays.toString(result));
    }
}
