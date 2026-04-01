package Patterns_2;

import java.util.Scanner;

public class Pattern12 {
    public static void main(String[] args) {

        print(5);

//        print fibonacci series in pyramid
        //0
        //1 1
        //2 3 5
        //8 13 21 34

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        for(int i =1; i <= n;i++){
//            System.out.print(a);
            for(int j = 1; j <= i; j++){
                System.out.print(a + "\t");
                int c = a+b;
                a = b;
                b = c;
            }
            System.out.println();
        }

    }


    public static void print(int n){
        int a  = 0;
        int b = 1;
        for(int i = 1; i <= n ; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(a);
                int c = a+b;
                a = b;
                b = c;
            }
            System.out.println();
        }
    }
}
