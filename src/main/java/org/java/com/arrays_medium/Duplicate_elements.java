package org.java.com.arrays_medium;

public class Duplicate_elements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};

        for(int i=0;i<arr.length;i++){

            boolean alreadyVisited=false;

            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    alreadyVisited=true;
                    break;
                }
            }

            if(!alreadyVisited){
                int count=0;
                for(int j=0; j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        count++;
                    }
                }
                if(count>1) System.out.println(arr[i]);
            }
        }
    }
}
