package Basics_1;

import java.util.Scanner;

public class GCD_LCM_9 {


    public static void main(String[] args) {

//        gcd_lcm(24, 36);

        //print GCD & LCM of the given number
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int original_a = a;
        int original_b = b;
        while(a % b != 0){
            int rem = a % b;
            a = b;
            b = rem;

        }
        int gcd = b;
        int lcm = (original_a * original_b) / gcd;
        System.out.println(gcd);
        System.out.println(lcm);
    }

    public static void gcd_lcm(int a, int b){

        int a1 = a;
        int b1 = b;

        while(a % b != 0){
            int rem = a%b;
            a = b;
            b = rem;

        }
        int gcd = b;
        int lcm = (a1*b1) / gcd;

        System.out.println(gcd);
        System.out.println(lcm);

    }
}
