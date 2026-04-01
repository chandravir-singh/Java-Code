package Sorting_Time_Space_13;

import java.util.Arrays;

public class BubbleSort_1 {

    //used for swapping ith and jth elements of array
    public static void swap(int [] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //return true if ith element is smaller than jth element
    public static boolean isSmaller(int [] arr, int i , int j){
        System.out.println("Comparing  " + arr[i] + " and "+ arr[j]);
        if(arr[i] < arr[j]){
            return true;
        } else{
            return false;
        }
    }

    public static void bubbleSort(int [] arr){
        for(int itr = 1; itr <= arr.length - 1; itr++){
            for(int j = 0; j < arr.length - itr ; j++){
                if(isSmaller(arr, j+1, j)){
                    swap(arr, j+1, j);
                }
            }
        }
    }

    public static void main(String[] args) {
        int [] arr = {5,9,8,2,1};
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));

    }
}
