package Stacks_8;

import java.util.Stack;

public class Ques8 {
    //sliding window maximum


    //this code have a complexity of O(n*window)
    public static void slidingWind(int [] arr, int window){
        for(int i = 0; i <= arr.length-window; i++){
            int max = arr[i];
            for (int j = i; j < i+window; j++){
                    if(max < arr[j]){
                        max = arr[j];
                    }

            }
            System.out.println(max);
            System.out.println(" -- ");
        }
    }

    //this code have a complexity of O(n)
    public static void slidingWindow(int [] arr , int k){
        Stack<Integer> st = new Stack<>();
        int [] nge = new int[arr.length];
        st.push(arr.length-1);
        nge[arr.length-1] = arr.length;

        for (int i = arr.length - 2; i >= 0 ; i--) {
            //-,answer, +
            while (st.size() > 0 && arr[i] >= arr[st.peek()]){
                st.pop();
            }
            if(st.size() == 0){
                nge[i] = arr.length;
            } else{
                nge[i] = st.peek();
            }
            st.push(i);
        }

        int j = 0;
        for(int i = 0; i <= arr.length - k ; i++){
            //enter the loop to find the maximum of window starting at i
            if(j < i){
                j = i;
            }
            while(nge[j] < i +k){
                j = nge[j];
            }
            System.out.println(arr[j]);
        }


    }

    public static void main(String[] args) {
        int [] arr = {2,9,3,8,1,7,12,6,14,4,32,0,7,19,8,12,6};
        slidingWindow(arr, 4);

        slidingWind(arr, 4);

    }
}
