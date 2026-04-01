package Recursion_10;

import java.util.Scanner;

//print decreasing number from n to 1
public class Ques1 {

//    public static void printDec(int n){
//        if(n == 1){
//            System.out.println(n);
//            return;
//        }
//        System.out.print(n + " ");
//        printDec(n-1);
//    }

    public static void printDecreasing(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        printDecreasing(n-1);
    }

    public static void main(String[] args) {
//        int n = 10;
//        printDec(n);

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        printDecreasing(a);
    }
}
