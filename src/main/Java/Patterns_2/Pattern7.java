package Patterns_2;

import java.util.Scanner;

public class Pattern7 {

    public static void main(String[] args) {

        print(5);

//        *
//         *
//          *
//           *
//            *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        //Method - 1 -> jaise normally krte h yeh bhi vaise hi krenge
//        int space = 0;
//        int star = 1;
//        for(int i =1; i <= a; i++){
////            System.out.println(space + " , " + star);
//            for(int k = 1; k <= space; k++){
//                System.out.print("\t");
//            }
//            for(int j = 1; j <= star; j++){
//                System.out.print("*\t");
//            }
//            System.out.println();
//            if(space < a){
//                space++;
//            }
//        }

        //Method - 2 -> sirf doublets pr * print krenge

        for(int i =1; i <= a; i++){
            for(int j = 1; j <= a; j++){
                if(i == j){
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
            for(int j = 1; j <= i; j++){
                if(j == i){
                    System.out.print("*");
                }  else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
