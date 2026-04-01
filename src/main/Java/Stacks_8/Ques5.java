package Stacks_8;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class Ques5 {

    public static int[] stockSpan(int[] arr){
        int [] span = new int[arr.length];

        Stack<Integer> st = new Stack<>();
        st.push(0);
        span[0]  = 1;
        for(int i = 1; i < arr.length; i++){
            // - , answer , +
            while(st.size() > 0 && arr[i] > arr[st.peek()]){
                st.pop();
            }
            if(st.size() == 0){
                span[i] = i+1;
            } else{
                span[i] = i - st.peek();
            }
            st.push(i);

        }
        System.out.println(" -- " + st);

        return span;
    }

    public static void main(String[] args) {
        //find the span (the largest number to the left)

        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();
        int [] arr = new int[a];
        for(int i =0; i < a; i++){
            arr[i] = sc.nextInt();
        }

        int [] span = new int[arr.length];

        Stack<Integer> st = new Stack<>();
        st.push(0);

        span[0] = 1;
        //algo - pop, answer, push
        for(int i =1; i < arr.length; i++){
            while(st.size() > 0 && arr[i] > arr[st.peek()]){
                st.pop();
            }
            if(st.size() == 0){
                span[i] = i+1;
            }else{
                span[i] = i-st.peek();
            }
            st.push(i);
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(span));
        System.out.println(st);

        int [] res = {6,2,5,4,5,1,6};

        System.out.println(Arrays.toString(res));

    }
}
