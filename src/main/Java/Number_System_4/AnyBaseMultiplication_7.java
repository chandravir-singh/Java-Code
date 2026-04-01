package Number_System_4;

import java.util.Scanner;

public class AnyBaseMultiplication_7 {

    public static int getProductWithASingleDigit(int b, int n1 , int d2){

        int returnValue = 0;
        int carry = 0;
        int power = 1;

        while(n1 > 0 || carry > 0){
            int d1 = n1 % 10;
            n1 = n1 / 10;
            int d = d1 * d2 + carry;
            carry = d / b;
            d = d % b;

            returnValue = returnValue + d * power;
            power = power * 10;

        }

        return returnValue;

    }

    public static int getSum(int b, int n1, int n2){
        int returnValue = 0;
        int carry = 0;
        int power = 1;

        while(n1 > 0 || n2 > 0 || carry > 0){
            int d1 = n1 % 10;
            int d2 = n2 % 10;
            n1 = n1 /10;
            n2 = n2 / 10;

            int d = d1 + d2 + carry;
            carry = d / b;
            d = d % b;

            returnValue += d * power;
            power = power * 10;


        }

        return returnValue;
    }

    public static int getMultiplication(int b, int n1, int n2){
        int returnValue = 0;
        int power = 1;

        while(n2 > 0){
            int d2 = n2 % 10;
            n2 = n2 / 10;
            int singlePrdct = getProductWithASingleDigit(b, n1, d2);
            returnValue = getSum(b, returnValue, singlePrdct * power);
            power = power * 10;
        }

        return returnValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int result = getMultiplication(b, n1, n2);
        System.out.println(result);
    }
}
