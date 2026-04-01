package Strings_7;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //String are immutable (we cannot change the strings' character)
        //reference is mutable but instance is not

//        String s0 = sc.nextLine(); // nextline ka mtlb h ki space ke sath read krega
//        String s1 = sc.next();   // iska mtlb h ki space tk hi read krega bss
//        String s2 = sc.next();
//        System.out.println(s0);
//        System.out.println(s1);
//        System.out.println(s2);

        String str = "Chandravir";
//        System.out.println(str);
//        System.out.println(str.length());

//        char ch = str.charAt(0);
//        System.out.println(ch);

//        str.charAt(0) = 's'; // will not work

//        for(int i =0 ; i < str.length(); i++){
////            char ch = str.charAt(i);
////            System.out.println(ch);
//
//            System.out.println(str.charAt(i));
//        }

//        System.out.println(str.substring(0,5));
//        System.out.println(str.substring(0));

//        String s1 = "Chandravir";
//        String s2 = "Singh";
//        String s3 = s1 + " " + s2;
//        System.out.println(s3);

        String s1 = "Hello";
        s1 += " ";
        s1 += "W";
        s1 += "o";
        s1 += 15;

//        System.out.println(s1);

//        System.out.println("Hello" + 10 + 20); //isme left to right evaluate ho rha h to isliye phle string bna
//        System.out.println(10 + 20 + "Hello");

        String s = "abc def ghi jkl";
        String s2 = "abc,def,ghi,jkl mno";
        String [] parts = s.split(" ");
        String [] partss = s2.split(",");
        for(String element : partss){
            System.out.println(element);
        }

    }
}
