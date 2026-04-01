package Arrays_5;

import java.util.ArrayList;

public class Ques14 {
    //Sort Array by Increasing Frequency
    //Input: nums = [1,1,2,2,2,3]
    //Output: [3,1,1,2,2,2]

    public static void sortArray(int [] arr){
        ArrayList<Integer> al = new ArrayList<>();

        for(int i = 1; i < arr.length; i ++){
            if(arr[i] != arr[i-1]){

                al.add(arr[i-1]);
            } else{
            }
        }
        System.out.println(al);

    }

    public static void main(String[] args) {
        int [] arr = {1,1,2,2,2,3};
        sortArray(arr);
    }

}
