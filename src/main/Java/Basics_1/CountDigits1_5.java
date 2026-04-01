package Basics_1;

import java.util.Scanner;

public class CountDigits1_5 {

    //count digits and print all the digits form left to right

    public static void main(String[] args) {

        digits(45612300);

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int count = 0;
        int temp = a;
        while(temp != 0){
            temp = temp/10;
            count++;
        }
        System.out.println(count);


        //humne idhar int isliye use kiya h kyuki
        // pow jo h n vo 100.0 m answer deta h or humko int chahiye
        int div = (int)Math.pow(10,count-1);
        System.out.println(div);

        while(div != 0){
            int quot = a/div;
            System.out.println(quot);
            a = a % div;
            div = div/10;
        }

    }

    public static void digits(int n){
        int count = 0;
        int a = n;
        while(a > 0){
            a = a/10;
            count++;
        }

        System.out.println(count);
         int d = (int)Math.pow(10, (count-1));
        System.out.println(d);

        while(d > 0){
            int q = n / d;
            System.out.println(q);

            n = n % d;
            d = d /10;
        }



    }

}
