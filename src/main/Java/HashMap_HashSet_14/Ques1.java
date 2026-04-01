package HashMap_HashSet_14;

import java.security.Key;
import java.util.HashMap;
import java.util.Set;

public class Ques1 {
    //highest frequency character

    public static void freqChar(String str){
        HashMap<Character, Integer> hm = new HashMap<>();
        for(int i =0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(hm.containsKey(ch)){
                int oldFreq = hm.get(ch);
                int newFre = oldFreq+1;
                hm.put(ch, newFre);
            } else{
                hm.put(ch, 1);
            }
        }

//        Set<Character> keys = hm.keySet();
//        for(Character ch : keys){
//            Integer val = hm.get(ch);
//            System.out.println(ch + " -- "+ val);
//        }

//        int maxFreq = hm.get(str.charAt(0));
        char maxFreqChar = str.charAt(0);
        for(Character key : hm.keySet()){
            if(hm.get(key) > hm.get(maxFreqChar)){
                maxFreqChar = key;
            }
        }
        System.out.println("Maximum frequency character is :- "+maxFreqChar);
    }

    public static void main(String[] args) {
        String str = "abracadabra";
        freqChar(str);

    }

}
