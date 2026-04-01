package Strings_7;

public class Ques4 {
    public static void main(String[] args) {

        //aaabbcccddaeef
        //1 -> abcdaef
        //2-> a3b2c3d2ae2f

        String str = "aaabbcccddaeef";
        String s2 = str.charAt(0) + "";
        String s1 = str.charAt(0) + "";
        for (int i = 1; i < str.length(); i++) {
            int count=0;
            if(str.charAt(i) == str.charAt(i-1)){
                count++;
            }else{
                s1 += str.charAt(i);
                s2 += str.charAt(i);
                s2 += count;
            }
        }
        System.out.println(s1);
        System.out.println(s2);
    }
}
