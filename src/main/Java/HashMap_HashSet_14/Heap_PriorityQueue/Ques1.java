package HashMap_HashSet_14.Heap_PriorityQueue;

import java.util.PriorityQueue;

public class Ques1 {

    //find kth largest number
    //space complexity - k
    //time complexity - nlogk

    public static void kthLargest(int [] arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i =0; i < arr.length; i++){
            if(i < k){
                pq.add(arr[i]);
            } else{
                if(arr[i] > pq.peek()){
                    pq.remove();
                    pq.add(arr[i]);
                }
            }
        }

        System.out.println("PQ -> "+pq);
        while(pq.size() > 0){
            System.out.println(pq.remove());
        }
    }

    public static void main(String[] args) {
        int [] arr = {15,12,2,9,20,15};
        kthLargest(arr, 3);

    }
}
