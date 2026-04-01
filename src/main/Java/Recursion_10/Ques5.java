package Recursion_10;

public class Ques5 {
    //power linear

    public static int power(int x, int n){
        if(n == 0){
            return 1;
        }
        int xnm1 = power(x, n-1);
        int xn = xnm1 * x;
        return xn;
    }

    public static void main(String[] args) {
        int a = power(2, 3);
        System.out.println(a);
    }

}
