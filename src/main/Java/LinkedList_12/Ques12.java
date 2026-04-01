package LinkedList_12;

public class Ques12 {
    //reverse linked list using pointer using recursion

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

        private void reversePRHelper(Node node){
            if(node == null){
                return;
            }
            reversePRHelper(node.next);
            if(node == tail){
                //nothing to do
            } else{
                node.next.next = node;
            }
        }
        public void reversePR(){
            reversePRHelper(head);
            head.next = null;
            Node temp = head;
            head = tail;
            tail = temp;
        }

    }

    public static void main(String[] args) {
        LList list = new LList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.display();
        list.reversePR();
        list.display();
    }
}
