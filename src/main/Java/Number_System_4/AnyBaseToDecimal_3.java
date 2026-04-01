package Number_System_4;

import java.util.Scanner;

public class AnyBaseToDecimal_3 {
    //Any base to decimal

    public static int getValueInDecimal(int n, int b1){

        int returnValue = 0;
        int power = 1;

        while(n > 0){
            int digit = n%10;
            n /= 10;

            returnValue += digit * power;
            power = power * b1;
        }


        return returnValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        int result = getValueInDecimal(n,b);
        System.out.println(result);
    }
}
