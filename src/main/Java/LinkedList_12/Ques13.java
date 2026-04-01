package LinkedList_12;

public class Ques13 {
    //reverse a linked list using data recursive
    //https://www.youtube.com/watch?v=aL3l2-S9koY&list=PL-Jc9J83PIiF5VZmktfqW6WVU1pxBF6l_&index=46

    public static class Node {
        int data;
        Node next;
    }

    public static class LList {
        Node head;
        Node tail;
        int size;

        void addLast(int val) {
            if (size == 0) {
                Node temp = new Node();
                temp.data = val;
                temp.next = null;

                head = tail = temp;

                size++;
            } else {
                Node temp = new Node();
                temp.data = val;
                temp.next = null;

                tail.next = temp;
                tail = temp;

                size++;
            }
        }

        public int size() {
            return size;
        }

        public int getFirst() {
            if (size == 0) {
                System.out.println("List is Empty");
                return -1;
            } else {
                return head.data;
            }
        }

        public void removeFirst() {
            if (size == 0) {
                System.out.println("List is Empty");
            } else if (size == 1) {
                head = tail = null;
                size = 0;
            } else {
                head = head.next;
                size--;
            }
        }

        public void display() {

            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            if (size == 0) {
                System.out.println("List is Empty");
            }
            System.out.println();
        }

        public void addFirst(int val) {
           Node temp = new Node();
            temp.data = val;
            temp.next = head;
            head = temp;

            if (size == 0) {
                tail = temp;
            }
            size++;
        }

        public void reverseDRHelper(Node right){
            if(right == null){
                return;
            }
            reverseDRHelper(right.next);

        }

        public void reverseDR(){
//            reverseDR(head);
        }



    }

}
