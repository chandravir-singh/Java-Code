package Arrays_5;

import java.util.Arrays;
import java.util.Scanner;

public class Ques4 {
    //    public static void main(String[] args) {
//
////        //summation of two arrays of same length
////
////        int[] a1 = {1, 2, 3, 4, 5};
////        int[] a2 = {9, 8, 9, 8, 9};
////        int[] ar3 = new int[a1.length > a2.length ? a1.length : a2.length];
////        int d = 0;
////        int c = 0;
////        for(int i = ar3.length-1; i >=0; i--){
////            d = a1[i] - a2[i]+c;
////            c = d/10;
////            d = d%10;
////            ar3[i] = d;
////            System.out.println(d);
////        }
////        System.out.println(Arrays.toString(ar3));
//
//        //sum of two arrays of different length
//
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr1 = new int[a];
//        for(int i = 0; i < arr1.length; i++){
//            arr1[i] = sc.nextInt();
//        }
//        int b = sc.nextInt();
//        int [] arr2 = new int[b];
//        for(int i = 0; i < arr2.length; i++){
//            arr2[i] = sc.nextInt();
//        }
//
//        int [] arr3 = new int[a > b? a : b];
//        int c = 0;
//        int i = arr1.length-1;
//        int j = arr2.length-1;
//        int k = arr3.length-1;
//
//        while(k >= 0){
//            int d = c;
//
//            if(i >= 0){
//                d +=arr1[i];
//            }
//            if(j >= 0){
//                d += arr2[j];
//            }
//            c = d/10;
//            d = d%10;
//
//            arr3[k] = d;
//
//            i--;
//            j--;
//            k--;
//        }
//        if(c != 0){
//            System.out.println(c);
//        }
//
//        for(int element : arr3){
//            System.out.println(element);
//        }
//
//    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr1 = new int[a];
        for(int i =0; i < arr1.length; i++){
            arr1[i] = sc.nextInt();
        }
        int b = sc.nextInt();
        int [] arr2 = new int[b];
        for(int i = 0; i < arr2.length; i++){
            arr2[i] = sc.nextInt();
        }

        int [] arr3 = new int[a > b ? a:b];
        int i = arr1.length-1;
        int j = arr2.length-1;
        int k = arr3.length-1;
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

        int carry = 0;
        while(k >= 0){
            int d = carry;
            if(i >= 0){
                d += arr1[i];
            }
            if(j >= 0){
                d += arr2[j];
            }

            carry = d/10;
            d = d%10;
            arr3[k] = d ;
            i--;
            j--;
            k--;
        }
        if(carry != 0){
            System.out.print(carry);
        }
        for(int elem:arr3){
            System.out.print(elem);
        }
    }
}
