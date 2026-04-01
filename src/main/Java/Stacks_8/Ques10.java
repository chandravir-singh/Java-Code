package Stacks_8;

import java.util.Stack;

public class Ques10 {
    //infix conversion - postfix and prefix

    public static int precedence(char op){
        if(op == '+' || op == '-'){
            return 1;
        } else if (op == '/' || op == '*') {
             return 2;
        } else{
            return 0;
        }
    }

    public static void conversion(String expr){

        Stack<String> postfix = new Stack<>();
        Stack<String> prefix = new Stack<>();
        Stack<Character> operands = new Stack<>();

        for(int i = 0; i < expr.length(); i++){
            char ch = expr.charAt(i);

            if(ch == '('){
                operands.push(ch);
            } else if ((ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                postfix.push(ch + "");
                prefix.push(ch + "");
            } else if (ch == ')') {
                while(operands.peek() != '('){
                    char op = operands.pop();

                    String postv2 = postfix.pop();
                    String postv1 = postfix.pop();
                    String postv = postv1 + postv2 +op;
                    postfix.push(postv);


                    String prev2 = prefix.pop();
                    String prev1 = prefix.pop();
                    String prev = op+prev1 + prev2;
                    prefix.push(prev);
                }
                operands.pop(); // poping the (
                
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while(operands.size() > 0 && operands.peek() != '(' && precedence(ch) <= precedence(operands.peek())){
                    char op = operands.pop();

                    String postv2 = postfix.pop();
                    String postv1 = postfix.pop();
                    String postv = postv1 + postv2 +op;
                    postfix.push(postv);


                    String prev2 = prefix.pop();
                    String prev1 = prefix.pop();
                    String prev = op+prev1 + prev2;
                    prefix.push(prev);
                }
                operands.push(ch); // pushing current operator
            }

        }

        while(operands.size() > 0){
            char op = operands.pop();

            String postv2 = postfix.pop();
            String postv1 = postfix.pop();
            String postv = postv1 + postv2 +op;
            postfix.push(postv);


            String prev2 = prefix.pop();
            String prev1 = prefix.pop();
            String prev = op+prev1 + prev2;
            prefix.push(prev);
        }
        System.out.println(postfix.pop());
        System.out.println(prefix.pop());

    }

    public static void main(String[] args) {
        String expr = "a+b*c";
        conversion(expr);
    }

}

