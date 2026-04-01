package Leetcode75;

public class Ques6 {
    //151. Reverse Words in a String

    public static String reverseWords(String str) {
        String [] words = str.trim().split(" ");
        StringBuilder sb = new StringBuilder();
        for(int i = words.length-1; i >= 0; i--){
            if(words[i].trim().isEmpty() == false){

                sb.append(words[i]);
                sb.append(" ");
            }
        }
        System.out.println("-"+sb+"-".trim());
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        String s = "the sky is blue";
        reverseWords(s);
    }
}
