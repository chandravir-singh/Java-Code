package Basics_1;

import java.math.BigInteger;

public class Practice {

    public static boolean countPlatesOnTable(int n,int R,int r) {
        // Write your code here
        int arTa = (int) ((22/7)*R*R);
        int arP = (int) ((22/7)*r*r);
        if(arTa >= arP*n){
            return true;
        }else{
            return false;
        }

    }

    public static long sumOrProduct(int n, int q) {
        long sum = 0;
        long prdct = 1;
        if(q == 1){
            for(int i =1; i <= n; i++){
                sum += i;
            }
            System.out.println(sum);
            return sum;
        } else{
            for(int j = 1; j <= n; j++){
                prdct *= j;
            }
            System.out.println(prdct);
            return prdct;
        }
    }

    public static int mySqrt(int x) {
        long sqrtRoot = 0;
        for(long i = 1; i*i <= x; i++){
            sqrtRoot = i;
        }
        System.out.println(sqrtRoot);
        return (int) sqrtRoot;
    }

    public static boolean isPalindrome(int x) {
        String st = String.valueOf(x);
        int i = 0;
        int j = st.length()-1;
        while(i < j){
            if(st.charAt(i) != st.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {

//        sumOrProduct(15,2);
//        BigInteger a = BigInteger.valueOf(1);
//        int q = 1052%10;
//        System.out.println(q);
        mySqrt(2147395600);

    }
}
