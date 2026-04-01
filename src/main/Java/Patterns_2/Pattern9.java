package Patterns_2;

import java.util.Scanner;

public class Pattern9 {
    public static void main(String[] args) {

//        print(5);

//        *   *
//         * *
//          *
//         * *
//        *   *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i = 1; i <= a; i++){
            for(int j = 1; j<= a; j++){
                if(i == j || i+j == a+1){
                    System.out.print("*\t");
                }else{
                    System.out.print("\t");
                }
            }
            System.out.println();
        }

    }


    public static void print(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i == j || i+j == n+1){
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
