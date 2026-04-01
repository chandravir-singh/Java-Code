package HashMap_HashSet_14.Heap_PriorityQueue;

import java.util.PriorityQueue;

public class Ques2 {
    //sort a nearly sorted array
    //space - O(k)
    //time - O(nlogk)
    //means ki every element move atmost either left or right by k times
    //231467589
    //123456789

    public static void nearlySortedArray(int [] arr, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i =0; i <= k; i++){
            pq.add(arr[i]);
        }

        for(int i = k+1; i < arr.length; i++){
            System.out.println(pq.remove());
            pq.add(arr[i]);
        }

        while(pq.size() > 0){
            System.out.println(pq.remove());
        }
    }

    public static void main(String[] args) {
        int [] arr = {2,3,1,4,6,7,5,8,9};
        nearlySortedArray(arr, 2);
    }



}
