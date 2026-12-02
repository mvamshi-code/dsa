package org.java.com.arrays_medium_2;

public class Leaders_in_an_array_opt {
    public static void main(String[] args) {
        int[] arr = {10, 22, 12, 3, 0, 6};
        int leader=arr[arr.length-1];
        System.out.println(arr[arr.length-1]);

        for(int i=arr.length-2; i>=0; i--){
            if(arr[i]>leader){
                System.out.println(arr[i]);
                leader=arr[i];
            }
        }
    }
}
