package Queue_11;

import java.util.*;

public class Queues {
    //it implements FIFO
    //queue is a interface

    public static void main(String[] args) {

//        Queue<Integer> qu = new ArrayDeque<>();
//        qu.add(10);
//        System.out.println(qu);
//        qu.add(20);
//        System.out.println(qu);
//        qu.add(30);
//        System.out.println(qu);
//
//        System.out.println(qu.peek());
//        System.out.println(qu);
//
//        System.out.println(qu.remove());
//        System.out.println(qu);
//        System.out.println(qu.remove());
//        System.out.println(qu);
//        System.out.println(qu.remove());
//        System.out.println(qu);

        Queue<Integer> qu = new ArrayDeque<>();
        qu.add(10);
        System.out.println(qu);

        qu.add(20);
        System.out.println(qu);

        qu.add(30);
        System.out.println(qu);

        System.out.println(qu.remove());
        System.out.println(qu);

        System.out.println(qu.peek());
        System.out.println(qu.remove());
        System.out.println(qu);

    }
}
