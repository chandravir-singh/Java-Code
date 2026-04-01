package Leetcode75;

public class Ques10 {

    //283. Move zeroes
    public static void moveZeroes(int[] nums) {
        int i =0;
        int j = 0;
        //0 to j-1 => non zero
        //j to i-1 => zero
        // i to end => unknown

        while(i < nums.length){
            if(nums[i] == 0){
                i++;
            } else{
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
        }
    }
}
