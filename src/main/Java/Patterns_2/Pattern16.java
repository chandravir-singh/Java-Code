package Patterns_2;

import java.util.Scanner;

public class Pattern16 {

//    1     1
//    12   21
//    123 321
//    1234321

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int col = 2*n-1;
        int space = 2*n-3;
        int star = 1;
        for(int i = 1; i <= n; i++){
//            System.out.print(star + " * "+ space+ " * "+ star);

            int colVal = 1;

            for(int j = 1; j <= star; j++){
                System.out.print(colVal +"\t");
                colVal++;
            }
            for(int j = 1; j <= space; j++){
                System.out.print("\t");
            }
            if(i == n){
                star--;
                colVal--;
            }
            for(int j = 1; j <= star; j++){
                colVal--;
                System.out.print(colVal +"\t");
            }

            space -= 2;
            star++;
            System.out.println();
        }


    }
}
