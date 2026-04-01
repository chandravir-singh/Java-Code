package Leetcode75;

import java.util.Arrays;

public class Ques5 {
    // 345. reverse vowel in a string

    public static String reverseVowels(String s) {
        char [] arr = s.toCharArray();
        int li = 0;
        int ri = s.length()-1;

        while(li < ri){
            if(isVowel(arr[li]) && isVowel(arr[ri])){
                char a = arr[li];
                arr[li] = arr[ri];
                arr[ri] = a;
                li++;
                ri--;
            } else if (isVowel(arr[li])) {
                ri--;
            } else if (isVowel(arr[ri])) {
                li++;
            } else{
                li++;
                ri--;
            }

        }
        System.out.println(Arrays.toString(arr));
        return new String(arr);

    }

    public static boolean isVowel(char ch){
        if(ch == 'a' || ch == 'A'){
            return true;
        } else if(ch == 'e' || ch == 'E'){
            return true;
        } else if(ch == 'i' || ch == 'I'){
            return true;
        } else if(ch == 'o' || ch == 'O'){
            return true;
        } else if(ch == 'u' || ch == 'U'){
            return true;
        } else{
            return false;
        }
    }

    public static void main(String[] args) {
        String s = "hello";
        reverseVowels(s);
    }

}
