package HashMap_HashSet_14;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Basic {
    public static void main(String[] args) {

        //Functions are put,get,contains key, keyset -->> all these functions are of O(1)

        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 135);
        hm.put("USA", 85);
        hm.put("Russia", 255);
        System.out.println(hm);

        hm.put("Nigeria", 15);
        hm.put("USA", 25);
        System.out.println(hm);

        System.out.println(hm.get("India"));
        System.out.println(hm.get("india")); //key is case-sensitive
        System.out.println(hm.get("Utopia"));

        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Utopia"));

        Set<String> keys = hm.keySet(); //this functions gives all keys of hashmap
        System.out.println("Keys --> "+keys);

        for(String key : hm.keySet()){
            Integer val = hm.get(key);
            System.out.println(key + " "+ val);
        }
        System.out.println("India "+hm.get("India"));

        HashSet<Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(1);
        System.out.println("Hashset -> "+hs);

    }
}
