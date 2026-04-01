package LinkedList_12;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Ques1 {
    //basics of linked list

    public static class Node {
        int data;
        Node next;
    }

    public static class LinkedList {
        Node head;
        Node tail;
        int size;

        //add last linked list
        public void addLast(int val) {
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

        public int size(){
            return size;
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

        public void removeFirst(){
            if(size == 0){
                System.out.println("List is Empty");
            } else if (size == 1) {
                head = tail = null;
                size = 0;
            } else{
                head = head.next;
                size--;
            }
        }

        public int getFirst(){
            if(size == 0){
                System.out.println("List is Empty");
                return -1;
            } else{
                return head.data;
            }
        }

        public int getLast(){
            if(size == 0){
                System.out.println("List is Empty");
                return -1;
            } else{
                return tail.data;
            }
        }

        public int getAt(int idx){
            if(size == 0){
                System.out.println("List is Empty");
                return -1;
            } else if (idx < 0 || idx >= size) {
                System.out.println("Invalid Arguments");
                return -1;
            } else{
                Node temp = head;
                for(int i =0 ;i < idx; i++){
                    temp = temp.next;
                }
                return temp.data;
            }
        }

        public void addFirst(int val){
            Node temp = new Node();
            temp.data = val;
            temp.next = head;
            head = temp;

            if(size == 0){
                tail = temp;
            }
            size++;
        }

        public void addAt(int idx, int val){
            if(idx < 0 || idx > size){
                System.out.println("Invalid Arguments");
            } else if (idx == 0) {
                addFirst(val);
            } else if (idx == size) {
                addLast(val);
            } else{
                Node node = new Node();
                node.data = val;

                Node temp = head;
                for(int i =0; i < idx-1;i++){
                    temp = temp.next;
                }
                node.next = temp.next;
                temp.next = node;
                size++;
            }
        }

        public void removeLast(){
            if(size == 0){
                System.out.println("List is Empty");
            } else if (size == 1) {
                head = tail = null;
                size = 0;
            } else{
                Node temp = head;
                for(int i =0; i < size-2; i++){
                    temp = temp.next;
                }
                tail = temp;
                temp.next = null;
                size--;
            }
        }

        private Node getNode(int idx){
            // use of reverseDI function

                Node temp = head;
                for(int i =0 ;i < idx; i++){
                    temp = temp.next;
                }
                return temp;
        }

        public void reverseDI(){
            //Data Iterative
            int li = 0;
            int ri = size -1;
            while(li < ri){

                Node left = getNode(li);
                Node right = getNode(ri);

                int temp = left.data;
                left.data = right.data;
                right.data = temp;


                li++;
                ri--;
            }

        }

        public void reversePI(){
            Node previous = null;
            Node current = head;

            while(current != null){
                Node oriCurrPos = current.next;

                current.next = previous;

                previous= current;
                current = oriCurrPos;
            }

            Node temp = tail;
            tail = head;
            head = temp;
        }

        public void removeAt(int idx){
            if(idx < 0 || idx >= size){
                System.out.println("Invalid Arguments");
            } else if (idx == 0) {
                removeFirst();
            } else if (idx == size-1) {
                removeLast();
            } else{
                Node temp = head;
                for(int i = 0; i < idx-1; i++){
                    temp = temp.next;
                }
                temp.next = temp.next.next;
                size--;
            }
        }
    }

//    public static void testList(LinkedList list) {
//        for (Node temp = list.head; temp != null; temp = temp.next) {
//            System.out.println(temp.data);
//        }
//        System.out.println(list.size);
//        if (list.size > 0) {
//            System.out.println(list.tail.data);
//        }
//    }


    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        LinkedList list = new LinkedList();
        String str = br.readLine();
        while (str.equals("quit") == false) {
            if (str.startsWith("addLast")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                list.addLast(val);
            } else if (str.equals("display")) {
                list.display();
            } else if (str.equals("size")) {
                System.out.println(list.size());
            } else if (str.equals("removeFirst")) {
                list.removeFirst();
            } else if (str.equals("getFirst")) {
                int val = list.getFirst();
                if(val != -1){
                    System.out.println(val);
                }
            } else if (str.equals("getLast")) {
                int val = list.getLast();
                if(val != -1){
                    System.out.println(val);
                }
            }else if (str.startsWith("getAt")) {
                int idx = Integer.parseInt(str.split(" ")[1]);
                int val = list.getAt(idx);
                if(val != -1){
                    System.out.println(val);
                }
            } else if (str.startsWith("addFirst")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                list.addFirst(val);

            } else if (str.startsWith("addAt")) {
                int idx = Integer.parseInt(str.split(" ")[1]);
                int val = Integer.parseInt(str.split(" ")[2]);
                list.addAt(idx, val);
            } else if(str.startsWith("removeLast")){
                list.removeLast();
            } else if (str.startsWith("reverseDI")){
                list.reverseDI();
                list.display();
            } else if (str.startsWith("reversePI")) {
                list.reversePI();
                list.display();
            } else if(str.startsWith("removeAt")){
                int val = Integer.parseInt(str.split(" ")[1]);
                list.removeAt(val);
            }

            str = br.readLine();
        }
    }

}
