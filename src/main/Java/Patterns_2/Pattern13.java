package Patterns_2;

import java.util.Scanner;

public class Pattern13 {

//    1
//    11
//    121
//    1331
//    14641

    public static void main(String[] args) {

        print(5);


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =0; i < n; i++){
            int icj = 1;  //combination i & j
            for(int j =0; j <= i; j++){
                System.out.print(icj +"\t");
                int icjp1 = icj * (i-j)  / (j+1); //iCj + 1 (plus)
                icj = icjp1;
             }
            System.out.println();
        }

    }

       public static void print(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
       }

}
