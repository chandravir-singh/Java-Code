package Patterns_2;

import java.util.Scanner;

public class Pattern18 {
//    *
//    *   *
//    *   *   *
//    *   *
//    *

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int col = (n/2) + 1;
//        System.out.println(col);
        int space = 2;
        int star = 1;
        for(int i = 1; i <= n; i++){
//            System.out.println(star + " , " + space);

            for(int j =1; j <= star; j++){
                System.out.print("*\t");
            }
            for(int j =1; j <= space; j++){
                System.out.print("\t");
            }
            System.out.println();

            if(i < col){
                star++;
                space--;
            }else{
                star--;
                space++;
            }

        }

    }

}
