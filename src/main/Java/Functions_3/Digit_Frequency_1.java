package Functions_3;

import java.util.Scanner;

public class Digit_Frequency_1 {

    public static int digitsFreq(int n, int a){
        int count = 0;
        while(n > 0){
            int rem = n%10;
            if(rem == a){
                count++;
            }
            n = n/10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();

        int result = digitsFreq(n,a);
        System.out.println(result);
    }
}
