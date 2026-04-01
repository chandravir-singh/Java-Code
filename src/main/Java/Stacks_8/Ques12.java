package Stacks_8;

import java.util.Stack;

public class Ques12 {
    //postfix evaluation and conversion
//    output will be value, infix and prefix

    public static void postFixEva(String expr){

        Stack<Integer> values = new Stack<>();
        Stack<String> infix = new Stack<>();
        Stack<String> prefix = new Stack<>();

        for(int i =0; i < expr.length(); i++){
            char ch = expr.charAt(i);

            if(ch == '+' || ch == '-' ||ch == '*' ||ch == '/'){

                int v2 = values.pop();
                int v1 = values.pop();
                int val = operation(v1, v2, ch);
                values.push(val);

                String infixV2 = infix.pop();
                String infixV1 = infix.pop();
                String infixVal = "(" + infixV1 + ch + infixV2 +")";
                infix.push(infixVal);

                String prefixV2 = prefix.pop();
                String prefixV1 = prefix.pop();
                String prefixVal = ch + prefixV1+ prefixV2;
                prefix.push(prefixVal);

            } else{
                values.push(ch -'0');
                infix.push(ch +"");
                prefix.push(ch +"");
            }

        }
        System.out.println("Value ->  "+values.pop());
        System.out.println("Infix ->  "+infix.pop());
        System.out.println("Prefix ->  "+prefix.pop());
    }

    public static int operation(int v1, int v2, char op){
        if(op == '+'){
            return v1+v2;
        } else if (op == '-') {
            return v1-v2;
        } else if (op == '*') {
            return v1*v2;
        } else{
            return v1/v2;
        }

    }

    public static void main(String[] args) {
        String expr = "264*8/+3-";
        postFixEva(expr);
    }
}
