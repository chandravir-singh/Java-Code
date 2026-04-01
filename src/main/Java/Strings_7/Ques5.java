package Strings_7;

public class Ques5 {
    public static void main(String[] args) {
        //convert a string into in such a way that lowercase into uppercase and vice-versa

//        StringBuilder str =new StringBuilder("cHaNdRaViR sInGh");
        StringBuilder str = new StringBuilder("cHaNdRaViR sInGh");
        for(int i =0; i < str.length();i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                char uc = (char) ('A' + ch - 'a');
                str.append(uc);
            } else if (ch >= 'A' && ch <= 'Z') {
                char lc = (char) ('a' + ch - 'A');
                str.append(lc);
            }

        }
        System.out.println(str);
    }
}
