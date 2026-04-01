package Arrays_5;

import java.util.Scanner;

public class Ques13 {
    public static void main(String[] args) {
        //find the first and last index of duplicates number
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr = new int[a];
        for(int i =0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int data = sc.nextInt();
        int lo = 0;
        int high = arr.length-1;

        int firstIndex = 0;
        while (lo <= high){
            int mid = (lo+high)/2;
            if (data > arr[mid]){
                lo = mid + 1;
            } else if (data < arr[mid]) {
                high = mid-1;
            } else{
                firstIndex = mid;
                high = mid -1;
            }
        }
        System.out.println(firstIndex);

        int low = 0;
        int hi = arr.length-1;

        int lastIndex = 0;

        while (low <= hi){
            int mid = (low+hi)/2;
            if (data > arr[mid]){
                low = mid + 1;
            } else if (data < arr[mid]) {
                hi = mid-1;
            } else{
                lastIndex = mid;
                low = mid + 1;
            }
        }
        System.out.println(lastIndex);
    }
}
