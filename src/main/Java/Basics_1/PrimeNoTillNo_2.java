package Basics_1;

import java.util.Scanner;

public class PrimeNoTillNo_2 {

    //print the all prime numbers from low to high(low and high is given)

    public static void main(String[] args) {

//        prime(2, 50);


        int prime = 0;
        Scanner sc = new Scanner(System.in);
        int low = sc.nextInt();
        int high = sc.nextInt();
        for(int n = low; n <= high; n++){
            int count = 0;

            //try to  divide n and increase count
            for(int div = 2; div*div <=n;div++){
                if(n%div == 0){
                    count++;
                    break;
                }
            }
            //try to  divide n and increase count

            if(count == 0){
                prime++;
                System.out.println(n);
                System.out.println("--" + n);
            }
        }

        

    }

    public static void prime(int low, int high){
        for(int i = low; i <= high; i++){
            int count = 0;
            for(int j = 2; j*j <= i; j++ ){
                if(i%j == 0){
                    count++;
                    break;
                }
            }
            if(count == 0){
                System.out.println(i);
            }


        }

    }
}
