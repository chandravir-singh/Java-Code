package Patterns_2;

import java.util.Scanner;

public class Pattern20 {
//    * ***
//    * *
//    *****
//      * *
//    *** *

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int middle = n/2;
        for(int i =1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i ==1){
                    if(j == 1 ||j >= middle+1){
                        System.out.print("*\t");
                    } else{
                        System.out.print("\t");
                    }
                } else if (i <= middle) {
                    if(j == 1 || j == middle+1){
                        System.out.print("*\t");
                    } else{
                        System.out.print("\t");
                    }
                } else if (i == middle+1) {
                    System.out.print("*\t");
                } else if (i <n) {
                    if(j == middle+1 || j == n){
                        System.out.print("*\t");
                    } else{
                        System.out.print("\t");
                    }
                }else{
                    if(j <= middle+1 || j ==n){
                        System.out.print("*\t");
                    } else{
                        System.out.print("\t");
                    }
                }
            }
            System.out.println();
        }

    }
}
