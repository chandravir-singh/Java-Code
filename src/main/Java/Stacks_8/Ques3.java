package Stacks_8;

import java.util.Scanner;
import java.util.Stack;

public class Ques3 {
    public static void main(String[] args) {

        //print true if bracket is balance otherwise false

        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        Stack<Character> stack = new Stack<>();
        for(int i =0 ; i < st.length(); i++){
            char ch = st.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            } else if (ch == ')') {
                if(stack.size() == 0){
                    System.out.println(false);
                    return;
                } else if (stack.peek() != '(') {
                    System.out.println(false);
                } else{
                    stack.pop();
                }
            }else if (ch == '}') {
                if(stack.size() == 0){
                    System.out.println(false);
                    return;
                } else if (stack.peek() != '{') {
                    System.out.println(false);
                } else{
                    stack.pop();
                }
            }else if (ch == ']') {
                if(stack.size() == 0){
                    System.out.println(false);
                    return;
                } else if (stack.peek() != '[') {
                    System.out.println(false);
                } else{
                    stack.pop();
                }
            }
        }
        if(stack.size() == 0) {
            System.out.println(true);
        }else{
            System.out.println(false);
        }
        

        
    }
}
