package Arrays_5;

import java.util.Scanner;

public class Ques9 {

    public static void subArray(int [] arr){

        for(int i =0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j; k++){
                    System.out.print(arr[k]);
                }
                System.out.println();
            }
        }

    }

    public static void main(String[] args) {
        //print sub-arrays of an array
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr =new int[a];
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }

        for (int i = 0 ; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                for(int k = i; k <= j;k++){
                    System.out.print(arr[k ] + "\t");
                }
                System.out.println();
            }
        }

        subArray(arr);
    }
}
