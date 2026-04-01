package Stacks_8;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class Ques4 {

    public static int[] nextGreaterElement(int[] arr) {
        int[] newArray = new int[arr.length];

        Stack<Integer> stack = new Stack<>();
        stack.push(arr[arr.length - 1]);
        newArray[arr.length - 1] = -1;

        for (int i = arr.length - 2; i >= 0; i--) {
            // - , answer , +
            while (stack.size() > 0 && arr[i] >= stack.peek()) {
                stack.pop();
            }
            if (stack.size() == 0) {
                newArray[i] = -1;
            } else {
                newArray[i] = stack.peek();
            }
            stack.push(arr[i]);

        }

        return newArray;
    }

    public static void main(String[] args) {

        //given an array find out the next greater element on the right

//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//
//        int [] a = new int[n];
//        int [] arr = new int[a.length];
//        for(int i = 0 ; i < a.length;i++){
//            a[i] = sc.nextInt();
//        }
//
//        //-(pop), a(answer), +(push)
//        //-a+
//
//        Stack<Integer> st = new Stack<>();
//        st.push(a[a.length-1]);
//        arr[a.length-1] = -1;
//        System.out.println(st);
//        System.out.println(Arrays.toString(arr));
//
//        for(int i = a.length-2;i >=0;i--){
//            while(st.size() > 0 && a[i]>=st.peek()){
//                st.pop();
//            }
//            if(st.size() == 0){
//                arr[i] = -1;
//            }else{
//                arr[i] = st.peek();
//            }
//            st.push(a[i]);
//        }
////        System.out.println(st);
//        System.out.println(Arrays.toString(arr));


        //for function call
        int[] arrr = {6,2,5,4,5,1,6};
        int[] ar = nextGreaterElement(arrr);
        System.out.println(Arrays.toString(ar));

        //method 2


    }

}
