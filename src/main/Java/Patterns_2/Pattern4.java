package Patterns_2;

import java.util.Scanner;

public class Pattern4 {
    public static void main(String[] args) {

//        print(5);

//        *****
//         ****
//          ***
//           **
//            *

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int star = a;
        int space = 0;
        for(int i = 1; i <= a; i++){
//            System.out.println(space + " , "+ star);   //this line print space and star respectively

            for(int j = 1 ; j <= space; j++){
                System.out.print("\t");
            }
            for(int k = 1; k <= star; k++){
                System.out.print("*\t");
            }
            System.out.println();

            space++;
            star--;
        }

    }

    public static void print(int n){
        int space = 0;
        int star = n;
        for(int i = 1; i <= n; i++){
//            System.out.println(star + " "+ space);

            for(int j = 1; j <= space; j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= star; j++){
                System.out.print("*");
            }
            System.out.println();

            space++;
            star--;
        }
    }

}
