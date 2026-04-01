package Patterns_2;

import java.util.Scanner;

public class Pattern6 {

    public static void main(String[] args) {

        print(5);


//        *** ***
//        **   **
//        *     *
//        **   **
//        *** ***

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int star = (a/2)+1;

        int space = 1;
        for(int i = 1; i <= a; i++){
//            System.out.println(star + " , " + space +" , " + star );

            for(int j = 1; j <= star ; j++){
                System.out.print("*\t");
            }
            for(int k = 1; k <= space; k++ ){
                System.out.print("\t");
            }
            for(int l =1; l <= star; l++){
                System.out.print("*\t");
            }
            System.out.println();


            if(i <= (a/2)){
                star--;
                space +=2;
            }else{
                star++;
                space -= 2;
            }

        }

    }


    public static void print(int n){
        int star = (n/2) + 1;
        int space = 1;
        for(int i = 1; i <= n; i++){
//            System.out.println(star + " " + space + " " + star);

            for(int j = 1; j <= star; j++){
                System.out.print("*");
            }
            for(int j =1; j <= space; j++){
                System.out.print(" ");
            }
            for(int j = 1; j <= star; j++){
                System.out.print("*");
            }


            if(i <= n/2){
//                System.out.println(i + " <= + " + n/2 + "  -> ");
                star --;
                space += 2;
            } else {
//                System.out.println(i + " >= + " + n/2 + "  -> ");
                star++;
                space -= 2;
            }
            System.out.println();

        }
    }

}
