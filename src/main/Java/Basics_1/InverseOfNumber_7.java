package Basics_1;

import java.util.Scanner;

public class InverseOfNumber_7 {

    //print the inverse of number means the index of one number is the value of the other number

    public static void main(String[] args) {

        rev(21453);

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int inv = 0;
        int op = 1; //original place
        while (a != 0) {
            int od = a % 10; //original digit
            int id = op;
            int ip = od;

            //make change to inv using ip(inverted position) and id (inverted digit)

            inv = inv + id * (int)Math.pow(10, ip-1);
            a= a / 10;
            op++;


        }
        System.out.println(inv);
    }


    public static void rev(int n){
        int inv = 0;
        int oriPos = 1;
        while(n != 0){
            int oriDig = n%10;
            int invDig = oriPos;
            int intPos = oriDig;

            //make changes to inv using ip and id
            inv = inv + invDig * (int)Math.pow(10, intPos-1);

            n = n/10;
            oriPos++;
        }
        System.out.println(inv);
    }

}
