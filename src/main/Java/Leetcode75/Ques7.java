package Leetcode75;

import java.util.Arrays;

public class Ques7 {
    //238. Product of Array Except Self
    public static int[] productExceptSelf(int[] arr) {
        int [] prefix = new int[arr.length];
        int [] sufffix = new int[arr.length];
        prefix[0] = 1;
        sufffix[arr.length-1] = 1;

        for(int i =1; i < arr.length; i++){
            prefix[i] = prefix[i-1] * arr[i-1];
        }
        for(int i = arr.length-2; i >= 0; i--){
            sufffix[i] = sufffix[i+1] * arr[i+1];
        }
        int [] ans = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            ans[i] = prefix[i] * sufffix[i];
        }
        System.out.println(Arrays.toString(ans));
        return ans;
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        productExceptSelf(arr);
    }
}
