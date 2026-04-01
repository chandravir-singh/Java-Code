package Strings_7;

public class Ques7 {
    public static void main(String[] args) {
        //Print all permutations of a string

        String str = "abc";
        int fact = 1;
        for(int i =1; i <= str.length();i++) {
            fact *= i;
            for (int j = 0; j < fact; j++) {
                StringBuilder s = new StringBuilder(str);
                int temp = j;
                for(int k = str.length(); k >= 1; k--){
                    int q = temp/k;
                    int r = temp%k;
                    System.out.print(s.charAt(r));
                    s.deleteCharAt(r);

                    temp = q;
                }
                System.out.println();
            }
        }
    }
}
