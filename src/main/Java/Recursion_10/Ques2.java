package Recursion_10;

//print numbers from 1 to n in increasing order
public class Ques2 {

//    public static void printInc(int n){
//        if(n == 1){
//            System.out.println(n);
//            return;
//        }
//        printInc(n - 1);
//        System.out.println(n + " ");
//    }

    public static void printIncreasing(int val){
        if(val == 0){
            return;
        }
        printIncreasing(val -1);
        System.out.println(val);
    }


    public static void main(String[] args) {
        int n = 10;
//        printInc(n);
        printIncreasing(n);
    }
}
