package HashMap_HashSet_14.Heap_PriorityQueue;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class Ques4 {
    ///merge k sorted list

    public static class Pair implements Comparable<Pair>{
        int li;
        int di;
        int val;

        Pair(int i, int di, int val){
            this.li = li;
            this.di = di;
            this.val = val;
        }

        @Override
        public int compareTo(Pair o) {
            return this.val-o.val;
        }
    }

    public static ArrayList<Integer> mergeKSortedArrays(ArrayList<ArrayList<Integer>> lists, int k) {
        ArrayList<Integer> rv = new ArrayList<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(int i = 0; i < lists.size(); i++){
            Pair p = new Pair(i,0, lists.get(i).get(0));
            pq.add(p);
        }

        while(pq.size() > 0){
            Pair p = pq.remove();
            rv.add(p.val);
            p.di++;

            if(p.di < lists.get(p.li).size()){
                p.val = lists.get(p.li).get(p.di);
                pq.add(p);
            }
        }

        return rv;

    }

}
