package org.java.com.arrays_medium;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Two_sum_hashmap {
    public static void main(String[] args) {
        int[] arr = {1,2 , 7, 11, 15};
        int target = 13;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            int targetNumber = target - arr[i];

            if(map.containsKey(targetNumber)){
                System.out.println(map.get(targetNumber) +" "+ i);
                break;
            }
            map.put(arr[i],i);
        }

    }
}
