package Basics_1;

import java.util.Scanner;

public class PrimeFactorization_10 {
    public static void main(String[] args) {

        prime(1440);

        //print all the prime factors of the given number
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

//        //isme time complexity jyda ho jayegi kyuki loop a tk chal rha h
//        for(int div = 2; div <= a; div++){
//            while(a % div == 0){
//                a = a / div;
//                System.out.println(div);
//            }
//
//        }


        //isme time complexity shi h kyuki root(a) tk chal rha h
        for(int div = 2; div*div <= a; div++){
            while(a % div == 0){
                a = a / div;
                System.out.println(div);
            }

        }
        //yeh isliye kyuki loop sirf root(a) tk chla h or
        // uske baad vhi ek last number h jo khud se divide hoga ya phir vo khud prime factor h
        if(a != 1){
            System.out.println(a);
        }
    }

    public static void prime(int n){
        for(int div = 2; div * div <= n; div++){
            while(n%div == 0){
                n = n/div;
                System.out.println(div);
            }
        }
        if(n != 1){
            System.out.println(n);
        }
    }

}
