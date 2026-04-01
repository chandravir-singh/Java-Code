import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class SortArray {

//    public static int sum(int [] arr, int n){
//        int missing = 0;
//        int count = 0;
//        for(int i =0; i < arr.length; i++){
//            count = count + arr[i];
//            int num = (n *(n+1))/2;
//            missing = num - count;
//        }
//        return missing;
//    }



    public static void main(String[] args) {

        int [] arr = {2,3,4,7,1,5};

        System.out.println(Arrays.toString(arr));
        for(int i =0; i < arr.length-1; i++){
            for(int j = i+1; j < arr.length; j++){
                int temp = 0;
                if(arr[i] > arr[j]){
                    System.out.println(Arrays.toString(arr));
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }



//
//        String str = "radar";
//        String st = "";
//        int a = str.length();
//        for(int i = a-1; i >= 0 ; --i){
//            st = st + str.charAt(i);
//        }
//        if(str.equals(st)){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//        {
//            "1Item":400,
//                "2Item":300,
//                "3Item":300,
//                "4Item":400,
//        }

//        int [] arr = {1,2,3,5};
//        int res = sum(arr, 5);
//        System.out.println(res);


//        int[] arr = {17, 18, 5, 4, 6, 1};
//        //[18,6,6,6,1,-1]
////        Stack<Integer> st = new Stack<>();
//        int[] newArray = new int[arr.length];
//        newArray[arr.length - 1] = -1;
//        for(int i =0; i < arr.length-1; i++){
//            int max = arr[i+1];
//            for(int j = i+1; j < arr.length; j++){
//                if(max < arr[j]){
//                    max = arr[j];
////                    System.out.println(max);
//
//                }
//            }
//            newArray[i] = max;
//        }
//        System.out.println(Arrays.toString(newArray));


//        int [] arr = {100,80, 60, 70, 60, 75, 85};
//        int [] na = new int[arr.length];
//        Stack<Integer> st = new Stack<>();
//        st.push(0);
//        na[0] = 1;
//        for(int i = 1; i < arr.length ; i++){
//            while (st.size() > 0 && arr[i] > arr[st.peek()]){
//                st.pop();
//            }
//            if(st.size() == 0){
//                na[i] = i+1;
//            } else{
//                na[i] = i - st.peek();
//            }
//            st.push(i);
//        }
//        System.out.println(Arrays.toString(na));






    }
}
