package org.java.com.arrays_medium_2;

import java.util.Arrays;

public class Longest_consecutive_sequence {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 101, 102, 103, 104, 105};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        int maxCount=0;
        int count=1;
        for(int i=0; i<arr.length-1; i++){
            if(arr[i+1]==arr[i]+1){
                count++;
                maxCount= Math.max(maxCount, count);
            }
            else count=1;
        }
        System.out.println(maxCount);
    }
}
