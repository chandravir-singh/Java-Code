package Arrays_5;

import java.util.Arrays;
import java.util.Scanner;

public class Ques3 {
//    public static void main(String[] args) {
//
//        //draw bar chart in which n of arrays given
//
//        Scanner sc =new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        int max = arr[0];
//        for(int i = 1; i < arr.length; i++){
//            if(max < arr[i]){
//                max = arr[i];
//            }
//        }
////        System.out.println(max);
//        for(int floor = max; floor >= 1; floor --){
//            for(int i = 0; i < arr.length; i++){
//                if (arr[i] >= floor){
//                    System.out.print("*\t");
//                }else{
//                    System.out.print("\t");
//                }
//            }
//            System.out.println();
//        }
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] ar = new int[n];
        for(int i =0; i < ar.length; i++){
            ar[i] = sc.nextInt();
        }
        int max = ar[0];
        for(int i = 0; i < ar.length; i++){
            if(max < ar[i]){
                max = ar[i];
            }
        }
        System.out.println(Arrays.toString(ar));
        for(int i = max; i >= 1; i--){
            for(int j = 0; j < ar.length; j++){
                if(ar[j] >= i){
                    System.out.print("*\t");
                }else{
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }
}