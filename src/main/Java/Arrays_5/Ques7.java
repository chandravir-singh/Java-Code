package Arrays_5;

import com.sun.jdi.ArrayReference;

import java.util.Arrays;
import java.util.Scanner;

public class Ques7 {

    //rotate an array by k number

    public static int [] reverse(int [] arr, int i, int j){
        int li = i;
        int ri = j;
        while(li < ri){
            int temp =  arr[li];
            arr[li] = arr[ri];
            arr[ri] = temp;
            li++;
            ri--;
            System.out.println("----");
        }
        System.out.println("reverse"+ Arrays.toString(arr));
        return arr;
    }

    public static int [] rotate(int [] arr, int k){
        k = k % arr.length;
        if(k < 0){
            k = k + arr.length;
        }
        //part 1
        reverse(arr,0, arr.length - k-1);

        //part 2
        reverse(arr, arr.length -k, arr.length-1 );

        //all
        reverse(arr, 0, arr.length -1);
        System.out.println("rotate" + Arrays.toString(arr));

        return arr;
    }

    public static void main(String[] args) {
        //rotation of an array by n numbers (left or right movement)
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        for(int i = 0 ;i < arr.length;i++){
//            arr[i] = sc.nextInt();
//        }

        int [] arr1 = {1,2,3,4,5,6,7};

        int [] ab = rotate(arr1, 3);
        System.out.println("main "+ Arrays.toString(ab));


    }
}
