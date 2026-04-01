package LinkedList_12;

public class Ques8 {
    //remove duplicates in a sorted list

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

        public int size(){
            return size;
        }

        public int getFirst(){
            if(size == 0){
                System.out.println("List is Empty");
                return -1;
            } else{
                return head.data;
            }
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

        public void display() {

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

        public void removeDuplicates(){
            LList res = new LList();

            while(this.size() > 0){
                int val = getFirst();
                this.removeFirst();

                if(res.size() == 0 || res.tail.data != val){
                    res.addLast(val);
                }
            }
            this.head = res.head;
            this.tail = res.tail;
            this.size = res.size;

        }

    }

    public static void main(String[] args) {
        LList list = new LList();
        list.addLast(10);
        list.addLast(10);
        list.addLast(10);
        list.addLast(20);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);
        list.addLast(40);
        list.addLast(50);
        list.addLast(50);

        list.display();
        list.removeDuplicates();
        list.display();
    }

}
