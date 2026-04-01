package HashMap_HashSet_14;

import java.util.HashMap;

public class Ques4 {
    //longest consecutive sequence

    //10,5,9,1,11,8,6,15,3,12,2
    //consecutive sequence will be -
    //1 2 3
    //5 6
    //8 9 10 11 12
    //15
    //longest consecutive sequence will be {8,9,10,11,12}
    // if there will be 2 sequence of same length then print those sequence of first occurring element (jiska phle starting point hoga)
    //time complexity should be O(n)

    public static void longestConsecutiveSeq(int [] arr){
        HashMap<Integer, Boolean> hm = new HashMap<>();
        for (int j : arr) {
            hm.put(j, true);
        }

        for(int elem : arr){
            if(hm.containsKey(elem - 1)){
                hm.put(elem, false);
            }
        }


        int maxStartingPoint = 0;
        int maxLength = 0;
        for(int val : arr){
            if(hm.get(val) == true){
                int tempLen = 1;
                int tempStartPoint = val;
                while(hm.containsKey(tempLen+tempStartPoint)){
                    tempLen++;
                }

                if(tempLen > maxLength){
                    maxLength = tempLen;
                    maxStartingPoint = tempStartPoint;
                }
            }

        }
        for(int i =0 ; i < maxLength; i++){
            System.out.println(maxStartingPoint + i);
        }

        for(int ele: hm.keySet()){
            boolean val = hm.get(ele);
//            System.out.println(ele + " "+ val);
        }
    }

    public static void main(String[] args) {
        int [] arr = {10,5,9,1,11,8,6,15,3,12,2};
        longestConsecutiveSeq(arr);
    }

}
