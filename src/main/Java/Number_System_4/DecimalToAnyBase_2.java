package Number_System_4;

import java.util.Scanner;

public class DecimalToAnyBase_2 {

    //decimal to any base

    public static int getValueBase(int n, int b){
        int returnValue = 0;
        int power = 1;

        while(n > 0){
            int digit = n%b;
            n = n/b;
            returnValue += digit * power;
            power = power * 10;
        }

        return returnValue;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        int result = getValueBase(n,b);
        System.out.println(result);
    }
}
