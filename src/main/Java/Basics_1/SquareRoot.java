package Basics_1;

public class SquareRoot {

    //find a square root of a given number

    public static void main(String[] args) {
        sqrt(100);
//        Scanner sc = new Scanner(System.in);
//        int tc = sc.nextInt();
//        for(int i =0; i <tc; i++){
//            int number = sc.nextInt();
//            for(int i = )
        int number = 38;
        for(int i = 1;i *i <= number; i++){
            System.out.println(i);
        }

    }

    public static void sqrt(int n){
        for(int i = 1; i <= n; i++){
            if(i*i < n){
                System.out.println(i*i);
            }
        }
    }


}

