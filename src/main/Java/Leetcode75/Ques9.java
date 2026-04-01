package Leetcode75;

public class Ques9 {
    //443. String Compression

    public static int compress(char[] chars) {
        StringBuilder sb = new StringBuilder();
        sb.append(chars[0]);
        int count = 1;
        for(int i =1; i < chars.length; i++){
            if(chars[i] == chars[i-1]){
                count++;
            } else{
                if(count > 1){
                    sb.append(count);
                }
                sb.append(chars[i]);
                count = 1;
            }
        }
        if(count > 1){
            sb.append(count);
        }

        for(int i =0; i < sb.length(); i++){
            chars[i] = sb.charAt(i);
        }
        System.out.println(sb);
        return chars.length;

    }

    public static void main(String[] args) {
        char [] ch = {'a','a','b','b','c','c','c'};
        compress(ch);
    }
}
