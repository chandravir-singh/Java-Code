package LinkedList_12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.SQLOutput;
import java.util.LinkedList;

public class Ques2 {
    //linked list to stack adapter

    public static class LLToStackAdapter {
        LinkedList<Integer> list;

        public LLToStackAdapter(){
            list = new LinkedList<>();
        }
        int size(){
            return list.size();
        }

        void push (int val){
            list.addFirst(val);
        }

        int pop(){
            if(size() == 0){
                System.out.println("Stack Underflow");
                return -1;
            } else{
                return list.removeFirst();
            }
        }

        int top(){
            if(size() == 0){
                System.out.println("Stack Underflow");
                return -1;
            } else{
                return list.getFirst();
            }

        }
        void display(){
            if(size() == 0){
                System.out.println("Stack is Empty");
            } else{
                for (int val : list) {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
        }

    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        LLToStackAdapter stack = new LLToStackAdapter();
        String str = br.readLine();
        while (!str.equals("quit")) {
            if (str.startsWith("push")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                stack.push(val);
            } else if (str.equals("pop")) {
                int val = stack.pop();
                if (val != -1) {
                    System.out.println(val);
                }
            } else if (str.equals("top")) {
                int val = stack.top();
                if (val != -1) {
                    System.out.println(val);
                }
            } else if (str.equals("size")) {
                System.out.println(stack.size());
            } else if (str.equals("display")) {
                stack.display();
            }

            str = br.readLine();
        }

    }


}
