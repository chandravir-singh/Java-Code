package Patterns_2;

import java.util.Scanner;

public class Pattern3 {


    public static void main(String[] args) {

        print(5);
//            *
//           **
//          ***
//         ****
//        *****

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int space = a-1;
        int star = 1;
        for(int i = 1; i <= a; i++){
//            System.out.println(space + "," + star);  //this line print number of space and star respectively

            for(int j = 1; j <= space; j++){
                System.out.print("\t");
            }
            for(int k = 1; k <= star; k++){
                System.out.print("\t*");
            }
            System.out.println();

            space--;
            star++;
        }

    }


    public static void print(int n){
        int space = n-1;
        int star = 1;
        for(int i = 1; i <= n; i++){

//            System.out.print(space + " "+ star);
            for(int j = 1; j <= space; j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= star; k++){
                System.out.print("*");
            }
            space--;
            star++;
            System.out.println();
        }
    }


}
