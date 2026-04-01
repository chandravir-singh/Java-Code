package Basics_1;

import java.util.Scanner;

public class FibonacciSeries_3 {
    public static void main(String[] args) {

        fib(10);


        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int a = 0;
        int b = 1;
        for(int i = 1; i <= number; i++){

            System.out.println(a);
            int c = a+b;
            a=b;
            b=c;


        }

    }

    private static void fib(int n){
        int a = 0;
        int b = 1;
        for(int i = 1; i <= n; i++){
            System.out.println(a);
            int c = a+b;
            a = b;
            b = c;
        }
    }


}
