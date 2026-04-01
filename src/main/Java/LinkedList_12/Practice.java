package LinkedList_12;

public class Practice {

    public static class Node{
        int data;
        Node next;
    }

    public static class LinkedList{
        Node head;
        int size;
        Node tail;

        void addLasth(int val){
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


        void addLast(int val){
            if(size == 0){
                Node temp = new Node();
                temp.data = val;
                temp.next = null;
                head = tail = null;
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

        int size(){
            return size;
        }

        public void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
//        void display(){
//            Node temp = head;
//            while(temp != null){
//                System.out.print(temp.data + " ");
//                temp = temp.next;
//            }
//            System.out.println();
//        }

    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(30);
//        ll.addLast(40);
        System.out.println(ll.size);
//        System.out.println(ll.head);
//        System.out.println(ll.tail);
        ll.display();
    }

}
