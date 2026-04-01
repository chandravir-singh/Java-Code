package HashMap_HashSet_14;

import java.util.HashMap;

public class Ques3 {
    //get common elements 2 or prints all the common elements in array with repetition

    public static void getCmnElem(int [] a1, int [] a2){
        HashMap<Integer, Integer> fmap = new HashMap<>();
        for(int elem: a1){
            if(fmap.containsKey(elem)){
                int of = fmap.get(elem);
                int nf = of+1;
                fmap.put(elem, nf);
            } else{
                fmap.put(elem, 1);
            }
        }

        for(int val : a2){
            if(fmap.containsKey(val) && fmap.get(val) != 0){
                System.out.println(val);
                int of = fmap.get(val);
                int nf = of - 1;
                fmap.put(val, nf);
            }
        }
    }

    public static void main(String[] args) {
        int [] a1 = {1,1,2,2,3,4,5};
        int [] a2 = {1,1,1,2,2,2,3,3,5};
        getCmnElem(a1,a2);
    }
}
