package LinkedList_12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;

public class Ques3 {
    //linked list to queue adapter

    public static class LLToQueueAdapter{
        LinkedList<Integer> list;

        public LLToQueueAdapter(){
            list = new LinkedList<>();
        }
        int size(){
            return list.size();
        }

        void add(int val){
            list.addLast(val);
        }

        int remove(){
            if(size() == 0){
                System.out.println("Queue underflow");
                return -1;
            } else{
                return list.removeFirst();
            }
        }

        int peek(){
            if(size() == 0){
                System.out.println("Queue Underflow");
                return -1;
            } else{
                return list.getFirst();
            }
        }

        void display(){
            if(size() == 0){
                System.out.println("Queue is Empty");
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
        LLToQueueAdapter queue = new LLToQueueAdapter();
        String str = br.readLine();
        while (!str.equals("quit")) {
            if (str.startsWith("add")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                queue.add(val);
            } else if (str.equals("remove")) {
                int val = queue.remove();
                if (val != -1) {
                    System.out.println(val);
                }
            } else if (str.equals("peek")) {
                int val = queue.peek();
                if (val != -1) {
                    System.out.println(val);
                }
            } else if (str.equals("size")) {
                System.out.println(queue.size());
            } else if (str.equals("display")) {
                queue.display();
            }

            str = br.readLine();
        }

    }

}
