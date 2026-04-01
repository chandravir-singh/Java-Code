package Number_System_4;

import java.util.Scanner;

public class AnyBaseToBase_4 {
    //any base to base
    //first we change into decimal and after decimal into required base

    public static int anyBaseToDecimal(int n, int b1){
        int returnValue = 0;
        int power = 1;
        while(n > 0){
            int digit = n%10;
            n = n / 10;

            returnValue += digit * power;
            power = power * b1;
        }
        return returnValue;
    }

    public static int decimalToAnyBase(int n, int b2){
        int returnValue = 0;
        int power = 1;

        while(n > 0){
            int digit = n%b2;
            n = n / b2;
            returnValue += digit * power;
            power = power *10;
        }

        return returnValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b1 = sc.nextInt();
        int b2 = sc.nextInt();
        int dec = anyBaseToDecimal(n,b1);
        int destinationNumber = decimalToAnyBase(dec, b2);
        System.out.println(destinationNumber);
    }
}
