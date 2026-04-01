package Functions_3;

import java.util.Scanner;

public class Functions {

    //using functions make our code -
//    1. Moduler
//    2. Easy to maintain  -- Do not voilate DRY (do not repeat yourself)

    public static int sq(int x){
        int xsquare = x*x;
        return xsquare;
    }

    public static int fact(int n){
        int f = 1;
        for(int i = 1; i <= n; i++){
            f *= i;
        }
        return f;
    }
    public static void display(int n, int r, int npr){
        System.out.println(n + "P"+ r + " = " + npr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();


        //yeh 2 cheeze repeat ho rhi h to isko avoid krne k liye function ka use krenge
//        int nfact = 1;
//        for(int i =1; i <= n; i++){
//            nfact *= i;
//        }
//
//        int nmrfact = 1;  // n minus r
//        for(int i =1; i <= n-r; i++){
//            nmrfact *= i;
//        }
//        int npr = nfact / nmrfact;
//        System.out.println(n + "P"+ r + " = " + npr);
//

        int nfact = fact(n);
        int nmrfact = fact(n-r);
        int npr = nfact / nmrfact;
        display(n, r ,npr);


        int i = sq(5);
        System.out.println(i);



    }
}
