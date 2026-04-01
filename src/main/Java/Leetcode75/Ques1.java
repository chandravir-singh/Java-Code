package Leetcode75;

public class Ques1 {
    // 1768. merge strings alternatively

    public  static String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();

        int i =0;
        int j = 0;
        boolean flag = true;
        while(i < word1.length() && j < word2.length()){
            if(flag){
                sb.append(word1.charAt(i));
                i++;
            } else{
                sb.append(word2.charAt(j));
                j++;
            }
            flag = !flag;
        }

        while(i < word1.length()){
            sb.append(word1.charAt(i));
            i++;
        }
        while(j < word2.length()){
            sb.append(word2.charAt(j));
            j++;
        }
        System.out.println(sb);
        return sb.toString();

    }

    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "defg";
        mergeAlternately(s1,s2);
    }
}
