package Strings_7;

public class Ques3 {
    public static void main(String[] args) {
        //equals & ==
        //== it check the address
        // equals it check the character (phle yeh address check krta h agr same hua to true nhi to phir character check krta h)
        //Don't use == use equals

//        StringBuilder sb = new StringBuilder("hello");
//        System.out.println(sb);
//
//        char ch = sb.charAt(0); //get
//        System.out.println(ch);
//
//        sb.setCharAt(0, 's'); //update
//        System.out.println(sb);
//
//        sb.insert(1,'y'); //insert
//        System.out.println(sb);
//
//        sb.deleteCharAt(0); //delete
//        System.out.println(sb);
//
//        sb.append('w');
//        System.out.println(sb);
//
//        System.out.println(sb.length());

        int n = 10000000;
        long start = System.currentTimeMillis();
//        String s = "";
//        for(int i =0; i < n;i++){
//            s += i;
//        }

        StringBuilder sb = new StringBuilder();
        for(int i =0; i<n;i++){
            sb.append(i);
        }

        long end = System.currentTimeMillis();
        long duration = end-start;
        System.out.println(duration);



    }
}
