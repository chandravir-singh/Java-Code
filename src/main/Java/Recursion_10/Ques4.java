package Recursion_10;

//find factorial using recursion
public class Ques4 {

//    public static int factorial(int n){
//        if(n == 0){
//            return 1;
//        }
////        int fnm1 =  factorial(n-1);
//        int fact = n*factorial(n-1);
//        return fact;
//    }

    public static int fact(int n){
//        int ft = 1;
        if(n == 1){
            return 1;
        }
        int a = fact(n-1);
        int ft =n * a;
        return ft;
    }

    public static void main(String[] args) {
        int a = 5;
//        int ab = factorial(a);
        int ab = fact(a);
        System.out.println(ab);
    }
}
