package Basics_1;

public class RotateNumber_8 {

    //rotate a number, n & k, n is numbr and k is kitne se rotate krna h

    public static void main(String[] args) {
        int a = rotate(51234, 7);
        System.out.println(a);
    }

    public static int rotate(int n, int k){
        int rotateNum = 0;
        int count = 0;
        int num = n;
        while (num > 0){
            num = num/10;
            count++;
        }
        //System.out.println(count);

        k = k% count;
        if( k < 0){
            k += count;
        }

        int divisor = 1;
        int multiplier = 1;
        for(int i = 1; i <= count; i++){
            if(i <= k){
                divisor = divisor*10;
            } else {
                multiplier *=10;
            }
        }

        int q = n/divisor;
        int r = n%divisor;

        rotateNum  = r*multiplier + q;



        return rotateNum;
    }

}
