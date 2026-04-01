package LinkedList_12;

public class Ques9 {
    //odd even list
    // means phle odd number set kro phir even number set kro without changing their order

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

        public void oddEven(){
            LList odd = new LList();
            LList even = new LList();

            while(this.size > 0){
                int val = this.getFirst();
                this.removeFirst();

                if(val%2 == 0){
                    even.addLast(val);
                } else{
                    odd.addLast(val);
                }
            }
            if(odd.size > 0 && even.size > 0) {
                odd.tail.next = even.head;
                this.head = odd.head;
                this.tail = even.tail;
                this.size = odd.size + even.size;
            } else if (odd.size > 0) {
                this.head = odd.head;
                this.tail = odd.tail;
                this.size = odd.size;
            } else if (even.size > 0) {
                this.head = even.head;
                this.tail = even.tail;
                this.size = even.size;
            }
        }
    }

    public static void main(String[] args) {
        LList list = new LList();
        list.addLast(2);
        list.addLast(9);
        list.addLast(7);
        list.addLast(8);
        list.addLast(1);
        list.addLast(6);
        list.addLast(5);
        list.addLast(4);

        list.oddEven();
        list.display();
    }
}
