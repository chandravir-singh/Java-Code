package Patterns_2;

import java.util.Scanner;

public class Pattern5 {



    public static void main(String[] args) {


        print(5);
//          *
//         ***
//        *****
//         ***
//          *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int space = (a / 2);
        int star = 1;
//        for(int i = 1; i <= a; i++){
//            System.out.println(space + " , " + star);
//
////            int b = (a/2);
////            int c = (a/2)+1;
////            System.out.print(b + " , "+ c);
////            System.out.println();
//
//            if(i < space){
//                space--;
//                star+=2;
//            } else if ( i == ((a/2)+1)) {
//                star = a;
//                space = 0;
//            } else{
//                space++;
//                star-=2;
////            }
//        }

        for (int i = 1; i <= a; i++) {
//            System.out.println(space + " , " + star);

            for(int j = 1; j <= space; j++){
                System.out.print("\t");
            }
            for (int k = 1; k <= star ; k++) {
                System.out.print("*\t");
            }



            if (i <= (a/2)) {
                space--;
                star += 2;
            } else {
                space++;
                star -= 2;
            }

            System.out.println();        }
    }


    public static void print(int n){
        int space = n/2;
        int star = 1;
        for(int i = 1; i <= n; i++){
//            System.out.println(space + " " + star);

            for(int j = 1; j <= space; j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= star; j++){
                System.out.print("*");
            }

            System.out.println();

            if(i<= n/2){
                star += 2;
                space--;
            } else{
                star -= 2;
                space++;
            }


        }
    }


}
