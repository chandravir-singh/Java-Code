package Arrays_5;

import java.util.Scanner;

public class Ques12 {
    public static void main(String[] args) {
        //ceil and floor
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr = new int[a];
        for(int i =0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        int data = sc.nextInt();

        int low = 0;
        int hi = arr.length-1;
        int ceil = 0;
        int floor = 0;

        while(low<=hi){
            int mid = (low+ hi)/2;
            if(data < arr[mid]){
                hi = mid-1;
                ceil = arr[mid];
            } else if (data > arr[mid]) {
                low = mid+1;
                floor = arr[mid];
            }  else{
                ceil = arr[mid];
                floor = arr[mid];
                break;
            }
        }
        System.out.println(ceil);
        System.out.println(floor);


    }
}
