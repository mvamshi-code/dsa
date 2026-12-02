package org.java.com.arrays_medium;

public class Prime {
    public static void main(String[] args) {
        int num=1;
        boolean isPrime=true;


        for(int i=1;i<=num/2;i++){
            if(num%i==0 && i!=1 && i!=num) isPrime=false;
        }

        System.out.println(isPrime);

    }
}
