package Leetcode75;

public class Ques8 {
    //334. Increasing Triplet Subsequence
    public static boolean increasingTriplet(int[] nums) {
        int fs = Integer.MAX_VALUE;
        int ss = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] <= fs){
                ss = fs;
                fs = nums[i];
            } else if (nums[i] <= ss) {
                ss = nums[i];
            } else{
                return true;
            }
        }
        return false;

    }
}
