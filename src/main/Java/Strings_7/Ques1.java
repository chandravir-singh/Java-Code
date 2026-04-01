package Strings_7;

public class Ques1 {
    public static void main(String[] args) {
        //print the substring of a string
        String a = "abcd";
        for(int i = 0; i < a.length(); i++){
            for(int j = i+1; j <= a.length();j++){
                System.out.println(a.substring(i,j));
            }
        }
    }
}
