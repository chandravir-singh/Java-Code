package Patterns_2;

import java.awt.desktop.SystemEventListener;
import java.util.Scanner;

public class Practice {

//            *
//           **
//          ***
//         ****
//        *****

    public static void star(int n){
        int space = n-1;
        int star = 1;
        for(int i = 1; i <= n; i++){
//            System.out.println(space+ " "+star);

            for(int sp = 1; sp <= space; sp++){
                System.out.print(" ");
            }
            for(int st = 1; st <= star; st++){
                System.out.print("*");
            }


            space--;
            star++;
            System.out.println();

        }
    }

    public static void p1(int n){
        for(int i = 1; i <= n; i++){
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            int star = 1;
            int space = n-1;
            for(int j= 1; j <= a; j++){


                    System.out.println(space + " " + star);

                star += 2;
                space--;


            }
        }
    }





    public static void main(String[] args) {
//        star(10);
        p1(4);
    }




}
