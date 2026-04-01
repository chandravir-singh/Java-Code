package Arrays_5;

import java.util.*;

public class Arrays {

    //1 -- Performance Implication

    //in dono m same time lgega kyuki humne isme address btaya h
    //arr ka jo address hoga usme 500*4 kr dege (4 bit) to vhan se address aa jayega
//    arr[500] = 700;
//    arr[800] = 700;


    public static void swap(int [] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {

        int[] one = new int[3];
        one[0] = 15;
        one[1] = 25;
        one[2] = 35;

        int [] two = one;
        two[1] = 5;

        //in dono ka same address hoga kyuki yeh dono ek ko hi point kr rhe h
        System.out.println(java.util.Arrays.toString(one));
        System.out.println(java.util.Arrays.toString(two));



        int [] arr = new int[5];
        arr[0] = 33;
        arr[1] = 40;
        arr[2] = 25;
        arr[3] = 96;
        arr[4] = 58;

//        for(int i =0; i < arr.length; i++){
//            System.out.println(arr[i]);
//        }

        //2 -- Assignment implication
//        int [] arr2 = arr;
//        arr2[2] = 999;
//
//        for(int i =0; i < arr.length;i++){
//            System.out.println(arr[i]);
//        }
//        for(int i =0; i < arr2.length;i++){
//            System.out.println(arr2[i]);
//        }

        // Function copy
        swap(arr, 0, 2);
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

    }
}
