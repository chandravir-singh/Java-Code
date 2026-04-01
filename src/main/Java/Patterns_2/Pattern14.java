package Patterns_2;

import java.util.Scanner;

public class Pattern14 {

    //print table in this format
//     2*1 = 2
//     2*2 = 4
//     2*3 = 6
//     2*4 = 8
//     2*5 = 10

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1; i <= 10; i++){
            System.out.println(n +" * " + i + " = "+ n*i);
        }

    }
}
