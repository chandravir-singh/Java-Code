package ArrayLists_6;

import java.util.ArrayList;

public class Ques1 {
    public static void main(String[] args) {
        //Remove a even number from an arraylist

        ArrayList<Integer> ar = new ArrayList<>();
        ar.add(1);
        ar.add(2);
        ar.add(3);
        ar.add(4);
        ar.add(4);
        ar.add(5);
        ar.add(6);
        ar.add(7);
        ar.add(8);
        System.out.println(ar);

        for(int i = ar.size()-1; i >=0;i--){
//        for(int i = 0; i < ar.size();i++){  //we cannot use this way because sometimes it can skip the index
            if(ar.get(i)%2 == 0){
                ar.remove(i);
                System.out.println(ar);
            }
        }
//        System.out.println(ar);

    }
}
