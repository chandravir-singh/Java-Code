package Basics_1;

import java.util.Scanner;

public class PrimeNumber_1 {

    //check whether the given number is  prime or not

    public static void main(String[] args) {

        primeNo();

        Scanner sc = new Scanner(System.in);

        //is vale m time limit exceed hoga kyuki time complexity bhttt jyda h
//        int a = sc.nextInt();
//        for(int i =1; i<=a;i++){
//            int number = sc.nextInt();
//            int count = 0;
//            for (int j = 1; j <= number; j++) {
//                if(number%j == 0){
//                    count++;
//                }
//            }
//            if(count == 2){
//                System.out.println("PN");
//            }else{
//                System.out.println("NPN");
//            }
//        }

        //to ab kya krenge ki hum ab n tk na lekr jakr root(n) tk lekr jayenge
        //isme hum 2 se start krenge or kisi bhi number ke dono factor root(n) se bde nhi ho skte
//        int a = sc.nextInt();
//        for(int i =1; i<=a;i++){
//            int number = sc.nextInt();
//            int count = 0;
//            for (int j = 2; j*j <= number; j++) {
//                if(number%j == 0){
//                    count++;
//                }
//            }
//            if(count == 0){
//                System.out.println("PN");
//            }else{
//                System.out.println("NPN");
//            }
//        }


        //isme ab agr or km time complexity km krni h to hum jaise hi 1 factor mila hum loop break kr denge
        int a = sc.nextInt();
        for(int i =1; i<=a;i++){
            int number = sc.nextInt();
            int count = 0;
            for (int j = 2; j*j <= number; j++) {
                if(number%j == 0){
                    count++;
                    break;
                }
            }
            if(count == 0){
                System.out.println("PN");
            }else{
                System.out.println("NPN");
            }
        }






    }

    public static void primeNo(){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 1; i <= t; i++){
            int n = sc.nextInt();
            int count= 0;
            for(int j = 2; j*j<= n; j++){
                if(n%j == 0){
                    count++;
                    break;
                }
            }
            if(count == 0){
                System.out.println("Prime");
            } else{
                System.out.println("Not Prime");
            }
        }
    }


}
