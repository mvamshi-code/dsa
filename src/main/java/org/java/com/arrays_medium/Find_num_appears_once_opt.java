package org.java.com.arrays_medium;

public class Find_num_appears_once_opt {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 4, 5, 3, 4, 7, 2};
        int xor=0;

        for(int i=0; i<arr.length;i++) {
            xor=xor ^ arr[i];
        }

        System.out.println(xor);
    }
}
