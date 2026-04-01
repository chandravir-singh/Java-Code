package Stacks_8;

import java.util.Stack;

public class Ques11 {
    //celebrity problem means known by everybody but knows nobody

    public static void findCelebrity(int[][] arr) {

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            st.push(i);
        }

        while (st.size() >= 2) {
            int i = st.pop();
            int j = st.pop();

            if (arr[i][j] == 1) {
                //if i knows j -> i is not celebrity
                st.push(j);
            } else {
                //if i doesn't know j -> j is not celebrity
                st.push(i);
            }
        }

        int potential = st.pop();
        for (int i = 0; i < arr.length; i++) {
            if (i != potential) {
                if (arr[i][potential] == 0 || arr[potential][i] == 1) {
                    System.out.println("None");
                    return;
                }
            }
        }
        System.out.println(potential);

    }

    public static void main(String[] args) {
        int[][] arr = {{0, 1, 0},
                {0, 0, 0},
                {0, 1, 0}};

//        int [][] arr = {{0, 1},
//                {1, 0}};
        findCelebrity(arr);
    }

}
