package Stacks_8;

import java.util.Stack;

public class Ques14 {
    //smallest number pattern
    //ddidiidi -> d means decreasing and i for increasing
    //and it should be 8 character long and answer should contain digits from 1 to 9 with no repetation
    //IP - idddiddd -> OP - 154329876
    // i i d i d d i d - IP
    //1 2 4 3 7 6 5 9 8 - OP

    public static void smallestNumPattern(String expr) {

        Stack<Integer> st = new Stack<>();
        int num = 1;

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            if (ch == 'd') {
                st.push(num);
                num++;
            } else {
                st.push(num);
                num++;

                while (st.size() > 0) {
                    System.out.print(st.pop());
                }
            }
        }
        st.push(num);
        while (st.size() > 0) {
            System.out.print(st.pop());
        }
    }

    public static void main(String[] args) {
        String st = "iididdid";
        smallestNumPattern(st);
    }

}
