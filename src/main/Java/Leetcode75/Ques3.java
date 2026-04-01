package Leetcode75;

import java.util.ArrayList;
import java.util.List;

public class Ques3 {
    //1431. Kids With the Greatest Number of Candies

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> l = new ArrayList<>();

        int max = candies[0];
        for(int val : candies){
            if(max < val){
                max = Math.max(max, val);
            }
        }
//        System.out.println(max);
        for(int val : candies){
            l.add(val + extraCandies >= max);
        }
        System.out.println(l);
        return l;
    }

    public static void main(String[] args) {
        int [] arr = {2,3,5,1,3};
        kidsWithCandies(arr, 3);
    }
}
