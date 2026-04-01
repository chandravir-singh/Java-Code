package Number_System_4;

import java.util.Scanner;

public class AnyBaseSubtraction_6 {

    public static int getDifference(int b, int n1, int n2){

        int returnValue = 0;
        int carry = 0;
        int power = 1;

        while (n2 > 0){
            int d1 = n1 % 10;
            n1 = n1 / 10;
            int d2 = n2 % 10;
            n2 = n2 / 10;

            int d = 0;
            d2 = d2 + carry;

            if(d2 >= d1){
                carry = 0;
                d = d2 - d1;
            } else{
                carry = -1;
                d = d2 + b - d1;
            }

            returnValue = returnValue + d * power;
            power = power * 10;
        }

        return returnValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int result = getDifference(b,n1,n2);
        System.out.println(result);

    }

}
