package org.java.com.arrays_medium;

public class Two_sum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        for(int i=0; i<arr.length; i++){
           for(int j=i; j<arr.length; j++){
               if(arr[i]+arr[j]==target){
                   System.out.println(arr[i] + " " + arr[j]);
                   break;
               }
            }
        }

    }
}
