package ArrayLists_6;

import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        //declare a arraylist

        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(list + "->" + list.size());

        //add a data in arraylist
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list + "->" + list.size());

        //insert
        list.add(1, 100);
        System.out.println(list + "->" + list.size());

        //get an element

        int val = list.get(1); //not list[1]
        System.out.println(val);

        //set an element
        list.set(1,200); //not list[1] = 200
        System.out.println(list + "->" + list.size());

        //delete
        list.remove(1);
        System.out.println(list + "->" + list.size());

        ArrayList<String> str = new ArrayList<>();
        str.add("Helloo");
        str.add("Chandravir");
        str.add("Singh");
        System.out.println(str + "->" + str.size());

//        for(int i = 0; i < list.size();i++){
//            System.out.println(list.get(i));
//        }

//        for(int element : list){
//            System.out.println(element);
//        }

        System.out.println(list);
        System.out.println(str);
    }
}
