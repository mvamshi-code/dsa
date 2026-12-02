package org.java.com.arrays;

public class If_sorted {
    public static void main(String[] args) {
        int[] arr={1,10,3,4,5};
        boolean is_sorted=true;

        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                is_sorted=false;
                break;
            }
        }
        System.out.println(is_sorted);
    }
}
