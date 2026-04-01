package HashMap_HashSet_14.Heap_PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

public class Basic {
    //add -- add or remove O(log n) m chlte h
    //remove -- O(logn)
    //peek - yeh O(1)

    public static void main(String[] args) {
//        PriorityQueue<Integer> pq = new PriorityQueue<>(); //isme chhoti value peek pr aayegi
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder()); // isme bfi value peek pr aayegi
        int [] ranks = {22,99,3,45,10,15,20,99};

        //isse hum sort bhi kr skte h ise heap sort khte h

        //is loop ki complexity nlogn h kyuki loop ki n or addition ki logn
        for(int val : ranks){
            pq.add(val);
        }
        System.out.println("Size --> "+pq.size());
        System.out.println("PQ -> "+ pq);

        //is loop ki complexity bhi nlogn h kyuki loop ki n or remove ki logn or peek ki O(1)
        while(pq.size() > 0){
            System.out.println(pq.peek()); // by default chhoti value print hoti h
            pq.remove();
        }

    }

}
