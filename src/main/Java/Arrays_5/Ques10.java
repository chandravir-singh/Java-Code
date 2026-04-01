package Arrays_5;

import java.util.Arrays;
import java.util.Scanner;

public class Ques10 {

    public static void subsets(int [] arr){
        int limit = (int)Math.pow(2, arr.length);
        for(int i = 0; i < limit; i++){
//            convert i to binary and use 0's and 1's
            String set = "";
            int temp = i;
            for(int j = arr.length-1 ; j >= 0; j--){
                int rem = temp%2;
                temp /= 2;
                if(rem == 0){
                    set = "-" + set;
                } else{
                    set = arr[j] + set;
                }
            }
            System.out.println(set);
        }
    }

    public static void main(String[] args) {
//        //print sub-set of an array
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//        int limit = (int)Math.pow(2, arr.length);
//        //convert i to binary and use 0's and 1's
//        for(int i =0; i < limit; i++){
//            String set = "";
//            int temp =i;
//            for(int j =arr.length-1 ; j >= 0;j--){
//                int r = temp%2;
//                temp = temp/2;
//                if(r == 0){
//                    set = "-\t" + set;
//                }else{
//                    set = arr[j]+ "\t" + set;
//                }
//            }
//            System.out.println(set);
//        }

        int [] array = {1,2,3};
        subsets(array);
    }
}