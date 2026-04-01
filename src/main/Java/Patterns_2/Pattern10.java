package Patterns_2;

import java.util.Scanner;

public class Pattern10 {
    public static void main(String[] args) {

        print(5);

//          *
//         * *
//        *   *
//         * *
//          *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int os = a/2;   //outer space
        int is = -1;    // inner space
        for(int i =1; i <= a; i++){
//            System.out.print(os + " , "+ is);

            for(int j = 1; j <= os; j++){
                System.out.print("\t");
            }
            System.out.print("*\t");
            for(int j = 1; j <= is; j++){
                System.out.print("\t");
            }

            if(i > 1 && i < a){
                System.out.print("*\t");
            }

            if(i <= a/2){
                os--;
                is += 2;

            }else{
                os++;
                is -= 2;
            }
            System.out.println();
        }

    }

    public static void print(int n){
        int outerSpace = n/2;
        int innerSpace = -1;
        for(int i = 1; i <= n; i++){
//            System.out.print(outerSpace + " " + innerSpace);

            for(int j = 1; j <= outerSpace; j++){
                System.out.print(" ");
            }

            System.out.print("*");

            for(int j = 1; j <= innerSpace; j++){
                System.out.print(" ");
            }
            if(i >1 && i < n){
                System.out.print("*");
            }

            if(i <= n/2){
                outerSpace--;
                innerSpace += 2;
            } else{
                outerSpace++;
                innerSpace -= 2;
            }
            System.out.println();

        }


    }
}
