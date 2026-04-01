package Basics_1;

import java.util.Scanner;

public class PythagoreanTriplets_11 {
    public static void main(String[] args) {


        boolean ab = pythagorean(5,4,3);
        System.out.println(ab);

        //check whether the given triplet is follow pythagorus theorem or not?
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = 0;
        if(a > b && a > c){
           max = a;
           boolean bol = ((max*max) == ((b*b) + (c*c)));
            System.out.println(bol);
//           if((max*max) == ((b*b)+(c*c))){
//                System.out.println(true);
//            }
        } else if (b > a && b >c) {
            max = b;
            boolean bol = ((max*max) == ((a*a) + (c*c)));
            System.out.println(bol);
        } else if (c > a && c > b) {
            max = c;
            boolean bol = ((max*max) == ((b*b) + (a*a)));
            System.out.println(bol);
        }
        //System.out.println(max);




    }

    public static boolean pythagorean(int a, int b, int c){
        int max = a;
        if(b >= max){
            max = b;
        }
        if(c >= max){
            max = c;
        }

        if(max == a){
            return (a * a) == ((b * b) + (c * c));
        } else if (max == b) {
            return (b * b) == ((a * a) + (c * c));
        } else {
            return (c * c) == ((b * b) + (a * a));
        }
    }

}
