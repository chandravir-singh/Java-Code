package Basics_1;

import java.util.Scanner;

public class CountDigits_4 {

    //count a digits in given number

    public static void main(String[] args) {






        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int count = 0;
        while (a != 0) {
            a = a / 10;
            count++;

            System.out.println(a);

        }
        System.out.println(count);
    }

    public static int digits(int n){
        int count = 0;
        while(n > 0){
            n = n/10;
            count++;
        }


        return count;
    }
}
