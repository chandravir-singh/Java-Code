package Basics_1;

import java.util.Scanner;

public class Basics {

    public static void main(String[] args) {

        //how to print in java

//        System.out.print("Hello World");
//        System.out.print("Hello World");
//
//        System.out.println("Hello World");
//        System.out.println("Hello World");
//
//        System.out.print("Hello World \n");
//        System.out.println("Hello World");

//        System.out.println("*");
//        System.out.println("**");
//        System.out.println("***");
//        System.out.println("****");
//        System.out.println("*****");

//        System.out.println("*\n**\n***\n****\n*****");.

        //print a Z
//        System.out.println("*****\n   *\n  *\n *\n*****");
//        System.out.println("*****");
//        System.out.println("   *");
//        System.out.println("  *");
//        System.out.println(" *");
//        System.out.println("*****");

        //variables in java
//        int x = 15;
//        int y = 10;
//        //x+y
//        int sum = x+y;
//        System.out.println("Sum of " + x + " and " + y + " is " + sum);
//        //x*y
//        int prd = x*y;
//        System.out.println("Product of " + x + " and " + y + " is " + prd);

//        // x/y, y/x, x%y, y%x

//        int v1 = x/y;
//        int v2 = y/x;
//        int v3 = x%y;
//        int v4 = y%x;
//        System.out.println(v1);
//        System.out.println(v2);
//        System.out.println(v3);
//        System.out.println(v4);

        //BODMAS xy/x+y
        //int expr = x*y/x+y;
//        int expr = (x*y)/(x+y);
//        System.out.println(expr);


        //conditional statements
//        int x = 11;
//        if(x%2  == 0){
//            System.out.println("Even");
//        }
//        else if(x%2 != 0){
//            System.out.println("Not equal to zero");
//        }
//        else{
//            System.out.println("Odd");
//        }
//        System.out.println("Helloo");

        //while loop
//        int i =0;
//        while(i <= 9){
//            System.out.println(i);
//            i++;
//        }
//        for(int i =0; i <=9; i++){
//            System.out.println(i);
//        }
//        System.out.println("Out of loop block");


        //input from user
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        for (int i =0 ; i <= a;i++){
//            System.out.println(i);
//        }
//        String a = sc.nextLine();
//        System.out.println("Hiii " + a);


        //now suppose if we want to use a int and string at same time then we use like this

        Scanner sc = new Scanner(System.in);
//        int number = sc.nextInt(); // if we use then we are unable to give input string then we use below method to avoid this bug
        int number = Integer.parseInt(sc.nextLine());
        String str = sc.nextLine();
        System.out.println("Dear " + str + ". Here is the counting ");
        for(int i = 1; i <= number; i++){
            System.out.println(i);
        }
    }



}
