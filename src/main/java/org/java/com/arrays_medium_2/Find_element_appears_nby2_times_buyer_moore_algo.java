package org.java.com.arrays_medium_2;

public class Find_element_appears_nby2_times_buyer_moore_algo {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2, 1, 1, 2, 1};

        int candidate=0;
        int count=0;

        for(int i=0; i<arr.length; i++){
            if(count==0){
                candidate=arr[i];
            }
            if(arr[i]==candidate){
                count++;
            }
            else{
                count--;
            }

        }
        System.out.println(candidate);
    }
}
