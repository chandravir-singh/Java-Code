package HashMap_HashSet_14.Heap_PriorityQueue;

import java.util.*;

public class Practice {

    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> hm = new PriorityQueue<>(Collections.reverseOrder());
        for(int i =0; i < nums.length; i++){
            hm.add(nums[i]);
        }
        System.out.println(hm);
        int val = 0;
        for(int i = 1; i <= k; i++){
            if(i == k){
                val =  hm.remove();
            } else{
                hm.remove();
            }
        }
        System.out.println(val);
        return val;

    }

    public static ArrayList<Integer> heapSort(ArrayList<Integer> arr, int n) {
        ArrayList<Integer> al = new ArrayList<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < n; i++){
            pq.add(arr.get(i));
        }
//        System.out.println(pq);
        while (pq.size() > 0){
            al.add(pq.peek());
            pq.remove();
        }
        System.out.println(al);
        return al;

    }

    public static int singleNumber(int[] nums) {
        int val = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int vl : nums){
            if(hm.containsKey(vl)){
                int of = hm.get(vl);
                int nf = of+1;
                hm.put(vl, nf);
            } else{
                hm.put(vl, 1);
            }
        }
        System.out.println("Hashmap -> "+hm);
        for(int vl : nums){
            if(hm.get(vl) == 1){
                val = vl;
                System.out.println(val);
                break;
            }
        }
        return val;

    }

    public static void main(String[] args) {

//        int [] arr = {3,2,1,5,6,4};
//        findKthLargest(arr,2);
//
//        ArrayList<Integer> al = new ArrayList<>();
//        al.add(10);
//        al.add(7);
//        al.add(8);
//        al.add(11);
//        System.out.println(al);
//        heapSort(al,4);

        int [] arr = {4,1,2,1,2};
        singleNumber(arr);

    }
}
