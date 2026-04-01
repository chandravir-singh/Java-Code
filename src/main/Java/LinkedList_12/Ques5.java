package LinkedList_12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ques5 {
    //middle of the linked list

    //do not use size property
    // only use iterative property and single traversal
    //for odd middle is easy
    //for even just previous element from second half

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

        public int mid(){
            Node slow = head;
            Node fast = head;

            while(fast.next != null && fast.next.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }

            return slow.data;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        LList list = new LList();
        String str = br.readLine();
        while (str.equals("quit") == false) {
            if (str.startsWith("add")) {
                int val = Integer.parseInt(str.split(" ")[1]);
                list.addLast(val);
            } else if (str.equals("mid")) {
                System.out.println("Middle is -->"+list.mid());
            }

            str = br.readLine();
        }

    }

}
