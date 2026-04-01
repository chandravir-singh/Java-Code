package Arrays_5;

import java.util.Arrays;
import java.util.Scanner;

public class Ques6 {

    public static void reverseArray(int [] array){
        int i = 0;
        int j = array.length - 1;
        while(i < j){
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;

            i++;
            j--;
        }
        System.out.println(Arrays.toString(array));
    }

    public static void main(String[] args) {
        //Reverse of an array
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//        int [] arrReverse = new int[a];
//        int start = 0;
//        int end = arr.length-1;
//        while(start < end){
//            int temp = arr[start];
//            arr[start] = arr[end];
//            arr[end] = temp;
//
//            start++;
//            end--;
//        }
//        System.out.println(Arrays.toString(arr));


        //2nd way
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int[] arr = new int[a];
//        int [] revArr = new int[a];
//
//        for(int i =0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//
//        for(int i =0; i < arr.length; i++){
//            revArr[i] = arr[arr.length-1-i];
//        }
//        System.out.println(Arrays.toString(revArr));

        int [] ar = {1,2,3,4,5};
        reverseArray(ar);








    }
}
