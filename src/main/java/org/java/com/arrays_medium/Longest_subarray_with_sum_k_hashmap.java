package org.java.com.arrays_medium;

import java.util.HashMap;

public class Longest_subarray_with_sum_k_hashmap {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1, 1};
        int k=5;

        int maxLength=0;
        int prefixSum=0;

        HashMap<Integer, Integer> map= new HashMap<>();
        map.put(0,-1);

        for(int i=0; i<arr.length; i++){
            prefixSum=prefixSum+arr[i];

            int requiredSum=prefixSum-k;

            if(map.containsKey(requiredSum)){
                int previousIndex = map.get(requiredSum);

                int length = i - previousIndex;
                maxLength = Math.max(maxLength, length);
            }

            if(!map.containsKey(prefixSum)){
                map.put(prefixSum, i);
            }

        }

        System.out.println(maxLength);
    }
}
