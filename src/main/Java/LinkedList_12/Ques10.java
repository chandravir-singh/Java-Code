package LinkedList_12;

public class Ques10 {
    //k reverse in linked list
    // 1 2 3 4 5 6 7 8 9 10 11 - input
    // 3 2 1 6 5 4 9 8 7 10 11 - output (reverse every 3 element )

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

        public void kReverse(int k) {
            LList prev = null;

            while (this.size > 0) {
                LList current = new LList();

                if (this.size >= k) {
                    for (int i = 0; i < k; i++) {
                        int val = this.getFirst();
                        this.removeFirst();
                        current.addFirst(val);
                    }
                } else {
                    int os = this.size;
                    for(int i =0 ; i < os; i++){
                        int val = this.getFirst();
                        this.removeFirst();
                        current.addLast(val);
                    }
                }
                if (prev == null) {
                    prev = current;
                } else {
                    prev.tail.next = current.head;
                    prev.tail = current.tail;
                    prev.size += current.size;
                }
            }

            this.head = prev.head;
            this.tail = prev.tail;
            this.size = prev.size;

        }


    }

    public static void main(String[] args) {
        LList list = new LList();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.addLast(6);
        list.addLast(7);
        list.addLast(8);
        list.addLast(9);
        list.addLast(10);
        list.addLast(11);

        list.display();
        list.kReverse(3);
        list.display();
    }

}
