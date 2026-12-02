package org.java.com.arrays_medium;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class Duplicate_elements_opt {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};

        HashSet<Integer> seen=new HashSet<>();
        HashSet<Integer> duplicates=new LinkedHashSet<>();

        for(int num: arr){
            if(!seen.add(num)){
                duplicates.add(num);
            }
        }

        System.out.println(duplicates);
    }
}
