package org.java.com.arrays;

import java.util.Arrays;

public class Reverse_array {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        Arrays.sort(arr);

        int first=0;
        int last = arr.length-1;

        while(first<last){
            int temp=arr[first];
            arr[first]=arr[last];
            arr[last]= temp;

            first++;
            last--;
        }

        System.out.println(Arrays.toString(arr));
    }

}
