package Stacks_8;

import java.util.Scanner;
import java.util.Stack;

public class Ques1 {
    public static void main(String[] args) {
        //count the number of brackets and element in a stack

        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Stack<Character> st1 = new Stack<>();
        Stack<Character> st2 = new Stack<>();
        Stack<Character> st3 = new Stack<>();
        Stack<Character> st4 = new Stack<>();
        for(int i =0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch == '(' || ch == ')'){
                st1.push(ch);
            }else if(ch == '{' || ch == '}'){
                st2.push(ch);
            }else if(ch == '[' || ch == ']'){
               st3.push(ch);
            }else{
               st4.push(ch);
            }
        }
        System.out.println("Stacks of ( and ) are " + st1 + "Size ->" + st1.size());
        System.out.println("Stacks of { and } are " + st2);
        System.out.println("Stacks of [ and ] are " + st3);
        System.out.println("Stacks of other elements are " + st4);


    }
}
