package LinkedList_12;

public class Ques17 {
    //intersection of linked list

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

    }

        public static int findIntersection(LList one, LList two){
            Node t1 = one.head;
            Node t2 = two.head;

            int delta = Math.abs(one.size - two.size);
            if(one.size > two.size){
                for(int i =0; i < delta; i++){
                    t1 = t1.next;
                }
            } else{
                for(int i =0; i < delta; i++){
                    t2 = t2.next;
                }
            }

            while(t1 != t2){
                t1 = t1.next;
                t2 = t2.next;
            }

            return t2.data;
        }



    public static void main(String[] args) {
        LList list1 = new LList();
        LList list2 = new LList();

        list1.addLast(12);
        list1.addLast(14);
        list1.addLast(16);
        list1.addLast(18);
        list1.addLast(20);
        list1.addLast(22);

        list2.addLast(7);
        list2.addLast(9);
        list2.addLast(12);
        list2.addLast(15);

        int res = findIntersection(list1, list2);
        System.out.println(res);


    }

}
