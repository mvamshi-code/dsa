package org.java.com.arrays_medium_2;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;

public class Find_element_appears_nby2_times {
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        int count=0;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<arr.length; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()>arr.length/2){
                System.out.println(entry.getKey());
                break;
            }
        }
        System.out.println(map);

    }
}
