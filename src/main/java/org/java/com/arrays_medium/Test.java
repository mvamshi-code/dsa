package org.java.com.arrays_medium;

import java.util.HashSet;

public class Test {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(10); // true
        System.out.println(set.add(20));  // true
        System.out.println(set.add(10));

        System.out.println(set);// false
    }
}
