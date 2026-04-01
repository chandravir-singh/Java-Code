package Basics_1;

import java.util.Scanner;

public class ReverseNumber_6 {


    //print the reverse of a number
    public static void main(String[] args) {




        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        while(a != 0){
            int b = a%10;
            System.out.println(b);
            a = a/10;
        }
    }

    public static void rev(int n){
        while(n > 0){
            int rem = n%10;
            System.out.println(rem);
            n = n/10;
        }
    }

}
