package Arrays_5;

import java.util.Arrays;

public class Ques8 {

    public static void inverse(int [] a){
        int [] inverse = new int[a.length];
        for(int i = 0; i < a.length; i++){
            int val = a[i];
            inverse[val] = i;
        }
        System.out.println(Arrays.toString(inverse));
    }

    public static void main(String[] args) {
//        //inverse of an array means 2 array honge 1 array m index pr value dusre array value index ka kaam kregi or index value ka
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        int [] invArr = new int[a];
//        for(int i = 0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        for(int i = 0; i < arr.length;i++){
//            int value = arr[i];
//            invArr[value] = i;
//        }
//        System.out.println(Arrays.toString(arr));
//        System.out.println(Arrays.toString(invArr));

        int [] arr = {1,2,3,0};
        inverse(arr);

    }




}
