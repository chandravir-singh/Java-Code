package Patterns_2;

import java.util.Scanner;

public class Pattern8 {
    public static void main(String[] args) {

        print(5);

//            *
//           *
//          *
//         *
//        *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        //Method -1 -> vhi h ki jaise krenge space or star kr lekr

        int space = a-1;
        int star = 1;
        for(int i = 1; i <=a ; i++){
//            System.out.println(space + " , " + star);

            for(int j = 1; j <= space; j++){
                System.out.print("\t");
            }
            for(int j = 1; j <= star; j++){
                System.out.print("*\t");
            }
            System.out.println();

            if(space >= 0){
                space--;
            }
        }

        //Method - 2 -> i,j = a+1 hoga vhan * star print kr denge

//        for(int i = 1; i <= a; i++){
//            for(int j =1; j <= a;j++){
//                if(i+j == a+1){
//                    System.out.print("*\t");
//                }else{
//                    System.out.print("\t");
//                }
//            }
//            System.out.println();
//        }
    }


    public static void print(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i+j == n+1){
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }


}
