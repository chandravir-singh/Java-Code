package Patterns_2;

import java.util.Scanner;

public class Pattern19 {

    //hour glass
//    *   *   *   *   *   *   *
//        *               *
//            *       *
//                *
//            *   *   *
//        *   *   *   *   *
//    *   *   *   *   *   *   *

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int space = 0;
        int star = a;
        for(int i = 1; i <= a; i++){
//            System.out.println(space + ","+star + "," + space);

            for(int j =1; j <= space; j++){
                System.out.print("\t");
            }
            for(int j = 1; j <= star; j++){

                if(i > 1 && i <= a/2 && j > 1 && j < star){
                    System.out.print("\t");
                } else {

                    System.out.print("*\t");
                }

            }

            System.out.println();


            if(i <= a/2){
                space ++;
                star -= 2;
            }else{
                space --;
                star += 2;
            }

        }

    }
}
