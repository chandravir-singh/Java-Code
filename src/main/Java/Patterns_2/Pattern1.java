package Patterns_2;

import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {

//        print(5);

//        *
//        **
//        ***
//        ****
//        *****

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i = 1; i <= a; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* \t");
            }
            System.out.println();
        }

    }

    public static void print(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
