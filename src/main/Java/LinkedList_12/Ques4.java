package LinkedList_12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ques4 {
    //kth element from the end without using size() property not directly and indirectly
    // use iterative approach, also you have to do single traversal solution

    public static class Node {
        int data;
        Node next;
    }



    public static class LL {
        Node head;
        Node tail;
        int size;

        void addLast(int val) {
            if(size == 0){
                Node temp = new Node();
                temp.data = val;
                temp.next = null;

                head = tail = temp;

                size++;
            } else{
                Node temp = new Node();
                temp.data = val;
                temp.next = null;

                tail.next = temp;
                tail = temp;

                size++;
            }
        }

        public int kthFromLast(int k) {
            Node slow = head;
            Node fast = head;

            if (k > size) {
                System.out.println("Invalid Arguments");
            } else {


                for (int i = 0; i < k; i++) {
                    fast = fast.next;
                }

                while (fast != tail) {
                    slow = slow.next;
                    fast = fast.next;
                }
            }

            return slow.data;
        }

    }

    public static void main(String[] args) {

        LL list = new LL();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(50);
        list.addLast(60);
        System.out.println(list.size);


        int a = 1;
//        list.kthFromLast(a);

        System.out.println("Last element from end "+a+" element is -->"+ list.kthFromLast(a));


    }

}
