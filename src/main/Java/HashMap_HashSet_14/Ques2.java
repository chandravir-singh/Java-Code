package HashMap_HashSet_14;

import java.util.HashMap;

public class Ques2 {
    //get common element
    public static void getCommonElement(int [] arr1, int [] arr2){
        HashMap<Integer, Integer> fmap = new HashMap<>();

        for(int i = 0; i < arr1.length; i++){
            if(fmap.containsKey(arr1[i])){
                int of = fmap.get(arr1[i]);
                int nf = of+1;
                fmap.put(arr1[i], nf);
            } else{
                fmap.put(arr1[i],1);
            }
        }

        for(int e : fmap.keySet()){
            int val = fmap.get(e);
            System.out.println(e + " "+ val);
        }

        for (int j : arr2) {
            if (fmap.containsKey(j)) {
                System.out.println(j);
                fmap.remove(j);
            }
        }
    }

    public static void main(String[] args) {
        int [] arr1 = {1,1,2,2,3,3,4,4,5};
        int [] arr2 = {1,2,2,2,4,5,6,7};
        getCommonElement(arr1, arr2);
    }

}
