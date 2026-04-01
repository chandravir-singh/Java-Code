package Strings_7;

import java.util.*;

public class Practice {

    public static void reverseString(char[] s) {
        char[] arr = new char[s.length];
        for (int i = 0; i < s.length; i++) {
            arr[i] = s[s.length - 1 - i];
        }
        System.out.println(Arrays.toString(arr));

    }

    public static String addStrings(String s1, String s2) {
        String res = "";
        long a = Long.parseLong(s1);
        long b = Long.parseLong(s2);
        long result = a + b;
        res = String.valueOf(result);
        return res;
    }

    public static int isPalindrome(String s) {
//        int a = 0;
//        String st = "";
//        for(int i = s.length()-1; i >= (s.length()/2); i-- ){
//            st = st + s.charAt(i);
//        }
//        System.out.println(st);
//        String aa = s.substring(0, s.length()/2);
//        System.out.println(aa);
//        if(st.equals(aa)){
//            a = 1;
//            return a;
//        } else{
//            return a;
//        }

        int start = 0;
        int end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return 0;
            }
            start++;
            end--;
        }
        return 1;


    }

    public static String reverse(String str) {
        //reverse a string using stack
        Stack<Character> st = new Stack<>();
        String s = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            st.push(ch);
            char nch = st.pop();
            s = s + nch;
        }
        System.out.println(s);
        return s;
    }

    public static String removeDuplicates(String str) {
        String s = "";
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) != str.charAt(j)) {

                }

            }
        }
        System.out.println(s);
        return s;

    }

    public static String reverseWords(String s) {
        String str = "";
        String[] arr = new String[s.length()];
        for (int i = 0; i < s.length(); i++) {
            arr = (s.split(" "));
        }
        System.out.println(Arrays.toString(arr));
        return str;
    }

    public static String reverseEqn(String str) {
        //reverse the eqn using stack
        Stack<Character> stack = new Stack<>();
        String s = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            stack.push(ch);
            char g = stack.pop();
            s += g;
        }
        System.out.println(s);
        return s;
    }

    public static String kevinStackProblem(String s) {
        // Write your code here.
        Stack<Character> stack = new Stack<>();
        StringBuilder revStr = new StringBuilder();

        // Push all characters onto the stack
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
        }

        // Pop all characters from the stack
        while (!stack.isEmpty()) {
            revStr.append(stack.pop());
        }
        System.out.println(revStr);

        return revStr.toString();
    }

    public static String canFormSecondString(String str1, String str2) {
//        ArrayList<Character> al = new ArrayList<>();
//        for (int i = 0; i < str2.length(); i++) {
//            char ch = str2.charAt(i);
//            al.add(ch);
//        }
//        System.out.println(al);
//        for(int j =0; j < str1.length(); j++){
//            char ch = str1.charAt(j);
//            for(int k = 0 ; k < al.size() ; k++){
//                if(ch == al.get(k)){
//                    al.remove(al.get(k));
//                }
//            }
//        }
//        System.out.println(al);
//        if(al.size() == 0){
//            System.out.println("YEs");
//            return "YES";
//        }else{
//            System.out.println("No");
//            return "NO";
//        }

        HashMap<Character , Integer > hm = new HashMap<>();
        for(int i = 0; i < str2.length(); i++){
            char ch = str2.charAt(i);
            if(hm.containsKey(ch)){
                int of = hm.get(ch);
                int nf = of+1;
                hm.put(ch, nf);
            } else {
                hm.put(ch, 1);
            }
        }
        System.out.println(hm);

        for(int i =0 ; i < str1.length(); i++){
            char ch = str1.charAt(i);
            if(hm.containsKey(ch)){
                int of = hm.get(ch);
                int nf = of-1;
                hm.put(ch, nf);
            }
        }
        System.out.println(hm);
        for(int i = 0 ; i < str2.length(); i++){
            char ch = str2.charAt(i);
            if(hm.get(ch) > 0){
                System.out.println("NO");
                return "No";
            }
        }
        System.out.println("YES");
        return "Yes";

    }

    public static String compressTheString(String s) {
        // Write your code here
        String str =  "";
        int count = 1;
        for (int i = 1; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    str += s.charAt(j);
                }
            }
        }
        count = 1;
        System.out.println(str);
        return str;
    }

    public static String removeConsecutive(StringBuilder str) {
        // Write your code here
        StringBuilder s = new StringBuilder();
        s.append(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                s.append(str.charAt(i));
            }
        }
        System.out.println(s);
        return s.toString();
    }

    public static String multiplyStrings(String a, String b) {
        Long a1 = Long.parseLong(a);
        System.out.println(a1);
        Long b1 = Long.parseLong(b);
        System.out.println(b1);
        long res = a1 * b1;
        String s = String.valueOf(res);
        System.out.println(s);
        return s;


    }

    public static ArrayList<String> distinctPalindrome(String s) {
        ArrayList<String> al = new ArrayList<>();
        for(int i =0; i < s.length(); i++){
            String subStr;
            for(int j = i+1; j <= s.length(); j++){
                subStr = s.substring(i, j);
                int li = 0;
                int ri = subStr.length()-1;
                System.out.println(subStr);
                boolean bl = true;
                while(li<= ri){
                    if(subStr.charAt(li) != subStr.charAt(ri)){
                        bl = false;
                    }
                    li++;
                    ri--;
                }
                if(bl){
                    al.add(subStr);
                }
            }
        }
        System.out.println(al);
        return al;
    }

    public static StringBuilder replaceSpaces(StringBuilder str) {

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(str.charAt(i) == ' '){
                System.out.println(i);
                sb.append("@40");
            }
            sb.append(str.charAt(i));
            System.out.print("--");
        }

        System.out.print(sb);
        return sb;
    }

    public static String reverseStr(String s, int k) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < k; i++){
            char ch = s.charAt(i);
            stack.push(ch);
        }
        System.out.println(stack);
        int a = stack.size();
        for(int i = 0; i < a; i++){
            sb.append(stack.pop());
        }
        System.out.println(sb);
        for(int i = k;i < s.length(); i++){
            sb.append(s.charAt(i));
        }
        System.out.println(sb);
        return sb.toString();
    }

    public static String convertStr(String s){
        Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            stack.push(ch);
        }
        System.out.println(stack);
        System.out.println(stack.peek());

        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < stack.size() ; i++){
            if(stack.peek() > '0' && stack.peek() <= '9'){
                int a = stack.pop();
                a -= '0';
                System.out.println(a);
                for(int j = 0; j < a; j++){
                    sb.append(stack.peek());
                }
                stack.pop();
            }
        }
        System.out.println(sb);

        return s;
    }

    public static boolean checkPalindrome(String str) {

        // WRITE YOUR CODE HERE
        str = str.replace(" ", "");
        str = str.toLowerCase();
        int i =0;
        int j = str.length()-1;
        return true;


    }



    public static void main(String[] args) {
//        String str = "rada0r", rev = "";
//        for(int i = str.length()-1; i >= 0; i--){
//            rev = rev+str.charAt(i);
//        }
//        System.out.println(rev);
//        for(int i = 0; i < str.length(); i++){
//            for(int j = i; j <= str.length(); j++){
//                System.out.println(str.substring(i,j));
//
//            }        }
//        String s1 = str.charAt(0)+"";
//        String s2 = str.charAt(0)+"";
//
//        for(int i = 1 ; i < str.length(); i++){
//            int count = 0;
//            if(str.charAt(i) == str.charAt(i-1)){
//                count++;
//            } else{
//                s1 += str.charAt(i);
//                s2 += str.charAt(i);
//                s2 += count;
//
//            }
//
//
//        }
//        System.out.println(s1);
//        System.out.println(s2);
//        char [] ch = {'h','e','l', 'l', 'o'};
//        reverseString(ch);
//
//        6520946 9
//        53221110 353690173
//        2972 198158101
//        961 4286993183

//       String s = "the word is hello";
        String a = "a b b a";
        StringBuilder sb = new StringBuilder();
        sb.append("a b a b");
        replaceSpaces(sb);
        List<Integer> li = new ArrayList<>();
        li.add(5);
        li.add(6);
        System.out.println(li);
        String st = "abchaa";
        reverseStr(st,2);
        String s = "a2b3c4";
//        convertStr(s);
        String s1 = "codingninjas";
        String s2 = "sing2";
        canFormSecondString(s1,s2);

    }

}
