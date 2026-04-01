//public class Ques {
//    public static void main(String[] args) {
////        Scanner sc= new Scanner(System.in);
////        int n = sc.nextInt();
////        int [] arr = new int[n];
////        for(int i =0; i < arr.length;i++){
////            arr[i] = sc.nextInt();
////        }
//////        System.out.println(arr);
////        for(int i = 0; i < arr.length; i++){
////            for (int j = i+1;j < arr.length; j++){
////                int temp = 0;
////                if(arr[j] < arr[i]){
////                    temp = arr[i];
////                    arr[i] = arr[j];
////                    arr[j] = temp;
////                }
////            }
////        }            System.out.println(Arrays.toString(arr));
//        String str = "radars", reverseStr = "";
//        int len = str.length();
//
//        for(int i = (len-1); i >= 0; i--){
//            reverseStr = reverseStr + str.charAt(i);
//        }
//        System.out.println(reverseStr);
//        if(str.toLowerCase().equals(reverseStr.toLowerCase())){
//            System.out.println("Palindrome");
//        }
//        else{
//            System.out.println("Not Palindrome");
//        }
//
//
//    }
//}


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//public class Main {
//
////    public static List<List<Integer>> subsets(int[] nums) {
////        List<List<Integer>> result = new ArrayList<>();
////        int n = nums.length;
////        int pow = (int) Math.pow(2, n);  // Total number of subsets (2^n)
////
////        for (int i = 0; i < pow; i++) {
////            List<Integer> subset = new ArrayList<>();
////            int temp = i;
////
////            for (int j = 0; j < n; j++) {
////                int rem = temp % 2;
////                temp /= 2;
////                if (rem != 0) {
////                    subset.add(nums[j]);
////                }
////            }
////
////            result.add(subset);
////        }
////
////        return result;
////    }
////
////    public static int removeElement(int[] nums, int val) {
////        int count = 0;
////        for(int i = 0; i < nums.length ; i++){
////            if(nums[i] != val){
////                count++;
////            }
////        }
////        return count;
////    }
////
////    public static void main(String[] args) {
////        int[] arr = {1, 2, 3};
////        int pow = (int) Math.pow(2, arr.length);
////        List<List<Integer>> result = new ArrayList<>();
//////        System.out.println(pow);
//////        for(int i = 0; i < pow; i++){
//////            String str = "";
//////            int [] subsets = new int[arr.length];
//////            int temp = i;
//////            for(int j =arr.length-1; j >= 0; j--){
//////                int rem = temp%2;
//////                temp /=2;
//////                if(rem == 0){
//////                    str = "-"+str;
//////                    subsets[j] = 0;
//////                }else{
//////                    str = arr[j] + str;
////////                    subsets[j] = arr[j] ;
//////                }
//////
//////            }
//////            System.out.println(str);
//////            System.out.println(Arrays.toString(subsets));
//////        }
////        for (int i = 0; i < pow; i++) {
////            List<Integer> subset = new ArrayList<>();
////            int temp = i;
////            for (int j = 0; j < arr.length; j++) {
////                int rem = temp % 2;
////                temp /= 2;
////                if (rem != 0) {
////                    subset.add(arr[j]);
////                }
////            }
////            result.add(subset);
////        }
//////        System.out.println(result);
////
//////        int[] nums = {1, 2, 3};
//////        List<List<Integer>> subsets = subsets(nums);
//////        System.out.println(subsets);
//////        Scanner sc = new Scanner(System.in);
//////        String st = sc.nextLine();
//////        int a = sc.nextInt();
//////        System.out.println("name " + st + "age " + a);
////
//////        int [] nums = {3,2,2,3};
//////        int re = removeElement(nums,3);
//////        System.out.println(re);
////
////        int [] af = {1,2,3,5};
////        int data =  6;
////        int idx = 0;
////        for(int i =0 ;i < af.length; i++){
////            if(af[i] > data ){
//////                System.out.println(i);
////                idx++;
////            } else if(af[i] < data){
//////                System.out.println(i+1);
////                idx++;
////            }
////        }
////        System.out.println(idx);
////
////
////    }
//
////    arr1[] = { 1, 0, -4, 7, 6, 4; }
////    arr2[] = { 0, 2, 4, -3, 2, 1 };
////    x = 8;
//
//    public static void pair(int [] a, int [] b, int x){
//        for(int i = 0;i < a.length; i++){
//            for(int j = 0; j < b.length; j++){
//                if(a[i]+b[j] == x){
//                    System.out.println(a[i] + " "+ b[j]);
//                }
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        int [] a1 = { 1, 0, -4, 7, 6, 4 };
//        int [] a2 = { 0, 2, 4, -3, 2, 1 };
//        pair(a1, a2, 8);
//
//
//        int [] arr = {9,3,7,1,2,4};
//        for(int i = 0; i < arr.length ; i++){
//            for(int j = i+1; j < arr.length; j++){
////                if()
//            }
//        }
//    }
//}

import java.util.regex.*;

public class Main {


//    Q1- Print 1 to 100 numbers using a recursive function.

//    q2-  Add these two matrices and to get the output.
//[1,2,3],
//        [4,5,6],
//        [7,8,9]
//
//        [9,8,7],
//        [6,5,4],
//        [3,2,1]

//    Q3- Print prime numbers between 1 to 1000.


    public static void main(String[] args) {
        //addMatrices();
        primeNumbers();

//        recursion(1);
        // Regular expression to match Hindi words
//        String regex = "[\\u0900-\\u097F]+";
//
//        // Replace all Hindi words with an empty string
//        String cleanedParagraph = paragraph.replaceAll(regex, "");
//
//        System.out.println("Original Paragraph: " + paragraph);
//        System.out.println("Cleaned Paragraph: " + cleanedParagraph);


//        int a = waterString("ZOPSMART");
//        System.out.println(a);
    }
//
//    public static String zigzag(String param1) {
//        int k = param1.length();
//        int n = 1;
//
//        // Find smallest n such that n^3 <= k < (n+1)^3
//        while (Math.pow(n + 1, 3) <= k) {
//            n++;
//        }
//
//        // If n is 1 (only one row), just return the input
//        if (n == 1) {
//            return param1;
//        }
//
//        // Create n rows
//        StringBuilder[] rows = new StringBuilder[n];
//        for (int i = 0; i < n; i++) {
//            rows[i] = new StringBuilder();
//        }
//
//        // Fill characters in zigzag manner
//        int row = 0;
//        boolean goingDown = true;
//
//        for (int i = 0; i < param1.length(); i++) {
//            rows[row].append(param1.charAt(i));
//
//            if (goingDown) {
//                row++;
//                if (row == n) {
//                    row = n - 2;
//                    goingDown = false;
//                }
//            } else {
//                row--;
//                if (row == -1) {
//                    row = 1;
//                    goingDown = true;
//                }
//            }
//        }
//
//        // Combine all rows into one string
//        StringBuilder result = new StringBuilder();
//        for (StringBuilder sb : rows) {
//            result.append(sb);
//        }
//
//        return result.toString();
//    }
//
//    public static int waterString(String param1) {
//        int n = param1.length();
//        if (n <= 2) return 0;
//
//        // Convert characters to ASCII values
//        int[] height = new int[n];
//        for (int i = 0; i < n; i++) {
//            height[i] = param1.charAt(i);
//        }
//
//        // Arrays for prefix max (left) and suffix max (right)
//        int[] leftMax = new int[n];
//        int[] rightMax = new int[n];
//
//        leftMax[0] = height[0];
//        for (int i = 1; i < n; i++) {
//            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
//        }
//
//        rightMax[n - 1] = height[n - 1];
//        for (int i = n - 2; i >= 0; i--) {
//            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
//        }
//
//        // Now calculate trapped water ONLY between index 1 to n-2
//        int trapped = 0;
//        for (int i = 1; i < n - 1; i++) {
//            int waterLevel = Math.min(leftMax[i], rightMax[i]);
//            if (waterLevel > height[i]) {
//                trapped += waterLevel - height[i];
//            }
//        }
//
//        return trapped;
//    }

    public  static void recursion(int n){
        if(n > 100){
            return;
        }
        System.out.println(n);
        recursion(n+1);
    }

    public static void addMatrices(){
        int[][] m1 = {{1,2,3}, {4,5,6}, {7,8,9}};
        int[][] m2 = {{9,8,7}, {6,5,4}, {3,2,1}};

        int[][] res = new int[3][3];

        for(int i = 0; i < 3; i++){
            for(int j = 0; j< 3; j++){
                res[i][j] = m1[i][j] + m2[i][j];
            }
        }

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void primeNumbers(){
        for(int n = 2; n <= 1000; n++){
            if(isPrime(n)){
                System.out.print(n + " ");
            }
        }
    }

    public static boolean isPrime(int n){
        if(n <= 1){
            return false;
        }
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n%i == 0){
                return false;
            }
        }
        return true;
    }






}


