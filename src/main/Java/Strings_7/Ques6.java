package Strings_7;

public class Ques6 {
    public static void main(String[] args) {
        //print a string with difference between two consecutive character
        String str = "abdgca";
        StringBuilder s = new StringBuilder();
        s.append(str.charAt(0));
        for(int i = 1; i < str.length();i++){
            int a = str.charAt(i) - str.charAt(i-1);
            s.append(a);
            s.append(str.charAt(i));

        }
        System.out.println(s);
    }
}
