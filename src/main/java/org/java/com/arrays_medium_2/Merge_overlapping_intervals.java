package org.java.com.arrays_medium_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge_overlapping_intervals {
    public static void main(String[] args) {
        int[][] intervals = {
                {1, 3},
                {15, 18},
                {8, 10},
                {2, 6}
        };

        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));

        //storing result
        List<int[]> result = new ArrayList<>();

        int start=intervals[0][0];
        int end=intervals[0][1];

        for(int i=1; i< intervals.length;i++){
            int currentStart=intervals[i][0];
            int currentEnd=intervals[i][1];

            if(currentStart<=end){
                end=Math.max(end,currentEnd);
            }
            else{
                result.add(new int[]{start,end});

                start=currentStart;
                end=currentEnd;
            }
        }

        result.add(new int[]{start,end});

        for(int[] interval: result){
            System.out.println(Arrays.toString(interval));
        }
    }
}
