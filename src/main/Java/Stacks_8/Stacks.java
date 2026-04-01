package Stacks_8;

import java.util.Stack;

public class Stacks {
    public static void main(String[] args) {
        //stacks use 3 functions
        //1. Push - it only add element data in stacks
        //2. Peek - it means to get a data, and it only shows top most element
        //3. Pop - it delete the data, and it can delete only top most data
        // size - it tells about the stacks size
        //it implements LIFO


        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        System.out.println(st);
        st.push(40);
        System.out.println(st);
        st.push(50);
        System.out.println(st);

        System.out.println(st.peek() + "  " + st.size());

        st.pop();
        System.out.println(st + " ->" + st.peek() + "  " + st.size());
        st.pop();
        System.out.println(st + " ->" + st.peek() + "  " + st.size());
        st.pop();
        System.out.println(st + " ->" + st.peek() + "  " + st.size());
        st.pop();
        System.out.println(st + " ->" + st.peek() + "  " + st.size());
        st.pop();
        System.out.println(st + " ->" + "  " + st.size());

//        Stack <Integer> st = new Stack<>();
//        st.push(10);
//        st.push(20);
//        System.out.println(st);
//        st.push(30);
//        st.push(40);
//        System.out.println(st);
//        System.out.println(st.peek()+ " "+st.size());

    }
}
