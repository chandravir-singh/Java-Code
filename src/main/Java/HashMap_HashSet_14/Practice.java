package HashMap_HashSet_14;

import kotlin.ranges.CharRange;

import java.util.*;

public class Practice {

    public static char findTheDifference(String s, String t) {
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i =0; i < t.length(); i++){
            char ch = t.charAt(i);
            if(hm.containsKey(ch)){
                int of = hm.get(ch);
                int nf = of+1;
                hm.put(ch, nf);
            } else{
                hm.put(ch, 1);
            }
        }

        for(int i =0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(hm.containsKey(ch)){
                int of = hm.get(ch);
                int nf = of-1;
                hm.put(ch, nf);
            }

        }
        char a = '0';
        for(Character ch : hm.keySet()){
            int val = hm.get(ch);
            if(val == 1){
                a = ch;
            }
        }
        System.out.println(a);
        System.out.println(hm);
        return '0';

    }

    public static int missingNumber(int[] nums) {
        int missingNum = 0;
        int max = nums.length;
        int min = 1;

        System.out.println(max + " "+ min);
        for(int i = min; i < max; i++){
            if(i != nums[i]){
                missingNum = i;
            }
        }
        System.out.println(missingNum);
        return 1;

    }

//    public static boolean wordPattern(String pattern, String s) {
//        HashMap
//
//    }

    public static boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int val: arr){
            hm.put(val, hm.getOrDefault(val, 0)+1);
        }
        System.out.println(hm);
        HashSet<Integer> freq = new HashSet<>();
        for(int fre :hm.values()){
            if(!freq.add(fre)){
                return false;
            }

        }
        return true;
    }

    public static void frequencyCount(int arr[], int N, int P) {
        // do modify in the given array
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int el : arr){
            hm.put(el, hm.getOrDefault(el, 0)+1);
        }
        for(int i = 1; i <= N; i++){
            if(hm.containsKey(i)){
                int val = hm.get(i);
                arr[i-1] = val;
            } else{
                arr[i-1] = 0;
            }
        }
        System.out.println(Arrays.toString(arr));
        //System.out.println(hm);
    }

    public static boolean isIsomorphic(String s, String t) {
        HashMap<Character, Integer> hms = new HashMap<>();
        HashMap<Character, Integer> hmt = new HashMap<>();
        for(int i = 0; i < s.length() ; i++){
            char ch = s.charAt(i);
            hms.put(ch, hms.getOrDefault(ch, 0)+1);

            char ch1 = t.charAt(i);
            hmt.put(ch1, hmt.getOrDefault(ch1, 0)+1);

            if(hms.get(ch) != hmt.get(ch1)){
                System.out.println("Not Equal");
                return false;
            }
        }

        return true;
    }


    public static void main(String[] args) {
        String s1 = "egg";
        String s2 = "add";
//        findTheDifference(s1, s2);
//        int [] arr = {9,6,4,2,3,5,7,0,1};
        int [] arr = {2,3,2,3,5};
//        missingNumber(arr);
//        boolean bl = uniqueOccurrences(arr);
//        System.out.println(bl);
//        frequencyCount(arr, 5,5);
        isIsomorphic(s1,s2);
    }

}
