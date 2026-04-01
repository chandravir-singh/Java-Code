package Patterns_2;

import java.util.Scanner;

public class Pattern15 {

//      1
//     232
//    34543
//     232
//      1

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int space = 2;
        int star = 1;
        int val = 1;
        for(int i =1; i <= n; i++){
//            System.out.println(space + " , " + star);

            for(int j = 1; j <= space; j++){
                System.out.print("\t");
            }
            int cval = val;   //column value
            for(int j = 1; j <= star; j++){
                System.out.print(cval + "\t");
                if(j <= star/2){
                    cval++;
                }else{
                    cval--;
                }

            }
            System.out.println();

            if(i <= n/2){
                space--;
                star +=2;
                val++;
            }
            else{
                space++;
                star -=2;
                val--;
            }
        }
    }
}
