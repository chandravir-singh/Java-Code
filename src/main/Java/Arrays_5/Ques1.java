package Arrays_5;

import java.util.Arrays;
import java.util.Scanner;

public class Ques1 {
        public static void main(String[] args) {

        // you have given an array of length n
        // find out the span(difference) between maximum and minimum elements
        //span means that difference
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < arr.length; i++){
            int element = sc.nextInt();
            arr[i] = element;
        }
        int max = arr[0];
        int min = arr[0];
        for(int i =0;i < arr.length; i++){
            if(max < arr[i]){
                max = arr[i];
            }
            if(min > arr[i]){
                min = arr[i];
            }
        }
        int span = max-min;
        System.out.println(Arrays.toString(arr));
        System.out.println(span);
    }



}
