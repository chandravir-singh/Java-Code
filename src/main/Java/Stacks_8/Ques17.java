package Stacks_8;

import java.util.Stack;

public class Ques17 {
    //prefix evaluation and conversion

    public static int operation(int v1, int v2, char ch){
        if(ch == '+'){
            return v1 + v2;
        }else if(ch == '-'){
            return v1 - v2;
        }else if(ch == '*'){
            return v1 * v2;
        }else{
            return v1 / v2;
        }
    }

    public static void prefixEval(String str){

        Stack<Integer> values = new Stack<>();
        Stack<String> infix = new Stack<>();
        Stack<String> postfix = new Stack<>();
        for(int i = str.length()-1; i >= 0; i--){
            char ch = str.charAt(i);

            if(ch == '+' || ch == '-' || ch == '/' || ch == '*'){
                int v1 = values.pop();
                int v2 = values.pop();
                int result = operation(v1, v2, ch);
                values.push(result);

                String infixV1 = infix.pop();
                String infixV2 = infix.pop();
                String infixRes = "(" + infixV1 + ch + infixV2 + ")";
                infix.push(infixRes);

                String postfixV1 = postfix.pop();
                String postfixV2 = postfix.pop();
                String postfixRes = postfixV1 + postfixV2 + ch;
                postfix.push(postfixRes);

            } else{
                values.push(ch - '0');
                infix.push(ch + "");
                postfix.push(ch + "");
            }


        }
        System.out.println("Values -> "+values.pop());
        System.out.println("Infix -> "+infix.pop());
        System.out.println("Postfix -> "+postfix.pop());

    }

    public static void main(String[] args) {
        String str = "-+2/*6483";
        prefixEval(str);
    }
}
