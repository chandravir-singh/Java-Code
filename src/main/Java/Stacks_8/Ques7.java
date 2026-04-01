package Stacks_8;

import java.util.Arrays;
import java.util.Stack;

public class Ques7 {
    //largest area histogram

    public static void areaHistogram(int [] arr){

        int [] rb = new int[arr.length]; //next smallest element index on the right
        Stack<Integer> stack = new Stack<>();
        stack.push(arr.length-1);
        rb[arr.length-1] = arr.length;
        for(int i = arr.length -2; i >= 0; i--){
            while(stack.size() > 0 && arr[i]  > arr[stack.peek()]){
                stack.pop();
            }
            if(stack.size() == 0){
                rb[i] = arr.length;
            } else{
                rb[i] = stack.peek();
            }
            stack.push(i);
        }

        int [] lb = new int[arr.length]; //next smallest element index on the left

        stack = new Stack<>();
        stack.push(0);
        lb[0] = -1;
        for(int i = 1; i < arr.length; i++){
            while(stack.size() > 0 && arr[i]  > arr[stack.peek()]){
                stack.pop();
            }
            if(stack.size() == 0){
                lb[i] = -1;
            } else{
                lb[i] = stack.peek();
            }
            stack.push(i);
        }

        int maxArea = 0;
        for(int i =0; i < arr.length; i++){
            int width = rb[i] - lb[i] -1;
            int area = arr[i] * width;
            if(area > maxArea){
                maxArea = area;
            }
        }
        System.out.println("Lb "+Arrays.toString(lb));
        System.out.println("Rb "+Arrays.toString(rb));
        System.out.println(maxArea);
    }

    public static void main(String[] args) {
//        int [] array = {4,5,7,2,3};
        int [] array = {6,2,5,4,5,1,6};
        areaHistogram(array);
    }

}
