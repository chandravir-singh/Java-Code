package Arrays_5;

import java.util.Scanner;

public class Ques5 {
//    public static void main(String[] args) {
//        //difference between two arrays
//
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr1 = new int[a];
//        for(int i = 0 ; i < arr1.length; i++){
//            arr1[i] = sc.nextInt();
//        }
//
//        int b = sc.nextInt();
//        int [] arr2 = new int[b];
//        for(int i = 0; i < arr2.length; i++){
//            arr2[i] = sc.nextInt();
//        }
//
//        int [] arr3 = new int[b];
//        int c = 0;
//
//        int i = arr1.length-1;
//        int j = arr2.length-1;
//        int k = arr3.length-1;
//
//        while(k >= 0){
//            int d = 0;
//            int a1v = i >= 0? arr1[i]:0;
//            if(arr2[j] + c >= a1v){
//                d = arr2[j] + c - a1v;
//                c = 0;
//            }
//            else{
//                d = arr2[j] + c + 10 - a1v;
//                c =- 1;
//            }
//
//            arr3[k] = d;
//            i--;
//            j--;
//            k--;
//
//        }
//        int idx = 0;
//        while(idx < arr3.length){
//            if(arr3[idx] == 0){
//                idx++;
//            }else{
//                break;
//            }
//        }
//        while(idx < arr3.length){
//            System.out.println(arr3[idx]);
//            idx++;
//        }
//    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] ar1 = new int[a];
        for(int i =0; i < ar1.length; i++){
            ar1[i] = sc.nextInt();
        }
        int b = sc.nextInt();
        int [] ar2 = new int[b];
        for(int i =0; i < ar2.length; i++){
            ar2[i] = sc.nextInt();
        }

        int [] diff = new int[a > b ? a : b];
        int carry = 0;
        int i = ar1.length - 1;
        int j = ar2.length - 1;
        int k = diff.length - 1;

        while(k >= 0){
            int d = 0;
            int ar1Var = i >= 0? ar1[i] : 0;

            if(ar2[j] + carry >= ar1Var){
                d = ar2[j] + carry - ar1Var;
                carry = 0;
            } else{
                d = ar2[j] + carry + 10 - ar1Var;
                carry = -1;
            }
            diff[k] = d;
            i--;
            j--;
            k--;
        }

        int idx = 0;
        while(idx < diff.length){
            if(diff[idx] == 0){
                idx++;
            } else{
                break;
            }
        }
        while(idx< diff.length){
            System.out.println(diff[idx]);
            idx++;
        }

    }
}

