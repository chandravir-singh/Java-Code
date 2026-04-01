package Basics_1;

import java.util.Scanner;

public class BenjaminBulbs_12 {
    public static void main(String[] args) {

       // bulbs(20);

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for(int i = 1; i*i <=a;i++){
            System.out.println(i*i);
        }
    }

    public static void bulbs(int a){
        for(int i = 1; i*i <= a; i++){
            System.out.println(i*i);
        }
    }
}