package Arrays_5;

import java.util.Scanner;

public class Ques2 {

    public static void main(String[] args) {

        //Find out the index of given data present in an arrays

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i =0; i< arr.length; i++){
            int a = sc.nextInt();
            arr[i]= a;
        }
        int find = sc.nextInt();
        int index = -1;
        for(int i =0 ; i< arr.length;i++){
            if(find == arr[i]){
                index = i;
                break;
            }

        }
        System.out.println(index);
    }


}
