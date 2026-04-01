package LinkedList_12;

import org.w3c.dom.Node;

import java.util.LinkedList;
import java.util.List;

public class Ques6 {
    //merge two sorted list

    public static class Node {
        int data;
        Node next;
    }

    public static class LList {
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

        public void display(){

            Node temp = head;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            if(size == 0){
                System.out.println("List is Empty");
            }
            System.out.println();
        }

        public static LList mergeTwoSortedLists(LList l1, LList l2){
            Node one = l1.head;
            Node two = l2.head;

            LList res = new LList();

            while(one != null && two != null){
                if(one.data < two.data){
                    res.addLast(one.data);
                    one = one.next;
                } else{
                    res.addLast(two.data);
                    two = two.next;
                }
            }

            while(one != null){
                    res.addLast(one.data);
                    one = one.next;
            }

            while(two != null){
                    res.addLast(two.data);
                    two = two.next;
            }

            return res;

        }

    }

    public static void main(String[] args) {
        LList l1 = new LList();
        LList l2 = new LList();

        l1.addLast(10);
        l1.addLast(20);
        l1.addLast(30);

        l2.addLast(15);
        l2.addLast(25);
        l2.addLast(35);


        LList list1 = LList.mergeTwoSortedLists(l1,l2);
        list1.display();
    }

}
