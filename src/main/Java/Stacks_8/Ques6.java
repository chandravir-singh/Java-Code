package Stacks_8;

import java.util.Arrays;
import java.util.Stack;

public class Ques6 {

    //input = a2(b)c3(d)
    //output = abbcddd

    public static void convert(String str) {
        String ns = "";
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length() - 1; i++) {
            char ch = str.charAt(i);
            int count = 0;
            if(ch >= '1' && ch <= '9'){
                count = str.charAt(i);
                for(int j = ch ; j < ch; j++){
                    stack.push(str.charAt(i+2));
                }
            }
            System.out.println(count);

        }
//        for(int i = 0; i < stack.size(); i++){
//            if(stack.peek() == )
//        }
        System.out.println(stack);
    }

    public static void main(String[] args) {
        String st = "2[c]3[b]4[a]";
        convert(st);


    }
}
