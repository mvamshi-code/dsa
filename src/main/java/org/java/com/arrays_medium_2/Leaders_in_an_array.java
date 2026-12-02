package org.java.com.arrays_medium_2;

public class Leaders_in_an_array {
    public static void main(String[] args) {
        int[] arr = {10, 22, 12, 3, 0, 6};

        for(int i=0; i<arr.length-1; i++){
            boolean isleader = true;
            for(int j=i+1; j< arr.length;j++){
                if(arr[i]<arr[j]){
                    isleader=false;
                    break;
                }
            }
            if(isleader) System.out.println(arr[i]);
        }
        System.out.println(arr[arr.length-1]);
    }
}
