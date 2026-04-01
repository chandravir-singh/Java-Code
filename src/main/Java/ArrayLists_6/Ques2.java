package ArrayLists_6;

import java.util.ArrayList;

public class Ques2 {

    public static boolean isPrime(int val){
        for(int div =2; div*div <= val; div-- ){
            if(val % div == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        //Remove a prime number from an arraylist

        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(7);
        ar.add(8);
        ar.add(16);
        ar.add(5);
        ar.add(13);
        ar.add(40);
        ar.add(21);
        System.out.println(ar);

        for (int i = ar.size()-1; i >=0 ; i--){
            int val = ar.get(i);
            if(isPrime(val)){
                ar.remove(i);
            }
        }
        System.out.println(ar);

    }
}
