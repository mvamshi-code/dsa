package org.java.com.arrays_medium_2;

import java.util.HashMap;
import java.util.HashSet;

public class Longest_consecutive_sequence_opt {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 101};

        HashSet<Integer> set = new HashSet<>();
        for(int num: arr){
            set.add(num);
        }


        int maxCount=0;

        for(int num: set){
            if(!set.contains(num-1)){
                int currentNum=num;
                int count=1;

                while(set.contains(currentNum+1)){
                    currentNum++;
                    count++;
                }

                maxCount = Math.max(maxCount, count);

            }

        }
        System.out.println(maxCount);
    }
}
