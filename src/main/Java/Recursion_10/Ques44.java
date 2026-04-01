package Recursion_10;

public class Ques44 {
    //print the sum of n natural numbers

    public static int sum(int n){
        if(n ==1){
            return 1;
        }
//        int snm1 = sum(n-1);
        int count = n+sum(n-1);
        return count;
    }

    public static void main(String[] args) {
        int n =5;
        System.out.println(sum(n));
    }

}
