package Stacks_8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class Practice {

    public static void stockSpan(int[] arr) {
        int[] span = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        span[0] = 1;
        for (int i = 1; i < arr.length; i++) {
            while (st.size() > 0 && arr[i] > arr[st.peek()]) {
                st.pop();
            }
            if (st.size() == 0) {
                span[i] = i + 1;
            } else {
                span[i] = i - st.peek();
            }
            st.push(i);
        }
        System.out.println(Arrays.toString(span));
    }

    public static void largestAreaHistogram(int[] arr) {
        int[] lb = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(0);
        lb[0] = -1;
        for (int i = 1; i < arr.length; i++) {
            while (st.size() > 0 && arr[i] < arr[st.peek()]) {
                st.pop();
            }
            if (st.size() == 0) {
                lb[i] = -1;
            } else {
                lb[i] = st.peek();
            }
            st.push(i);
        };
        System.out.println(Arrays.toString(lb));


        int[] rb = new int[arr.length];
        st = new Stack<>();
        st.push(arr.length - 1);
        rb[arr.length - 1] = arr.length;
        for (int i = arr.length - 2; i >= 0; i--) {
            while (st.size() > 0 && arr[i] < arr[st.peek()]) {
                st.pop();
            }
            if (st.size() == 0) {
                rb[i] = arr.length;
            } else {
                rb[i] = st.peek();
            }
            st.push(i);
        }
        System.out.println(Arrays.toString(rb));
    }

    public static void secondLargest(List<Integer> arr) {
        for (int i = 0; i < arr.size(); i++) {
            for (int j = i; j < arr.size(); j++) {
                if (arr.get(i) > arr.get(j)) {
                    int temp = arr.get(i);
                    arr.set(i, arr.get(j));
                    arr.set(j, temp);
                }
            }
        }
//        System.out.println(Arrays.toString(arr));
        System.out.println("Second largest no. is " + arr.get(arr.size() - 2));
    }

    public static void celebrityProblem(int[][] arr) {

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            st.push(i);
        }
        while (st.size() >= 2) {
            int a = st.pop();
            int b = st.pop();

            if (arr[a][b] == 1) {
                //a knows b this means a is not celebrity
                st.push(b);
            } else {
                //b doesn't know a this means b is not celebrity
                st.push(a);
            }
        }
        int pot = st.pop();

        for (int i = 0; i < arr.length; i++) {
            if (i != pot) {
                if (arr[i][pot] == 0 || arr[pot][i] == 1) {
                    System.out.println("None");
                    return;

                }
            }
        }
        System.out.println(pot);

    }

    //for infix evaluation //->
    public static int precedence(char operator) {
        if (operator == '+') {
            return 1;
        } else if (operator == '-') {
            return 1;
        } else if (operator == '*') {
            return 2;
        } else {
            return 2;
        }
    }

    public static int operation(int v1, int v2, char operator) {
        if (operator == '+') {
            return v1 + v2;
        } else if (operator == '-') {
            return v1 - v2;
        } else if (operator == '*') {
            return v1 * v2;
        } else {
            return v1 / v2;
        }
    }

    public static void infixEvaluation(String expr) {
        Stack<Integer> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);
            if(ch == '('){
                operators.push(ch);
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                while(operators.size() > 0 &&
                operators.peek() != '(' &&
                precedence(ch) <= precedence(operators.peek())){
                        char op = operators.pop();

                        int v2 = operands.pop();
                        int v1 = operands.pop();

                        int opVar = operation(v1, v2, op);
                        operands.push(opVar);
                    }
                    operators.push(ch);

                
            } else if (Character.isDigit(ch)) {
                operands.push(ch-'0');
            } else if (ch == ')') {
                while(operators.peek() != '('){
                    char op = operators.pop();

                    int v2 = operands.pop();
                    int v1 = operands.pop();

                    int opVar = operation(v1, v2, op);
                    operands.push(opVar);
                }
                operators.pop();
            }


        }
        System.out.println(operands.peek());
    }

    public static void postfixConv(String expr){
        Stack<Integer> val = new Stack<>();
        Stack<String> prefix = new Stack<>();
        Stack<String> infix = new Stack<>();

        for(int i = 0; i < expr.length(); i++){
            char ch = expr.charAt(i);

            if(ch == '+' || ch == '-' || ch == '*' || ch == '/'){

                int val2 = val.pop();
                int val1 = val.pop();
                int res = operation(val1, val2, ch);
                val.push(res);

                String iv2 = infix.pop();
                String iv1 = infix.pop();
                String iv = iv1 + ch + iv2;
                infix.push(iv);

                String pv2 = prefix.pop();
                String pv1 = prefix.pop();
                String pv = ch + pv1 + pv2;
                prefix.push(pv);


            } else{
                val.push(ch-'0');
                prefix.push(ch +"");
                infix.push(ch+"");
            }

        }
        System.out.println("Val -> " + val);
        System.out.println("Prefix -> "+prefix);
        System.out.println("Infix -> "+ infix);

    }

    public static ArrayList<Integer> missingNumber(int [] arr, int n){
        //IP - 1 2 4 6
        //OP - 3 5

        int start = arr[0];
        int end = arr[arr.length-1];
        System.out.println(start);
        System.out.println(end);
//        System.out.println(num);
        ArrayList<Integer> al = new ArrayList<>();
        for(int i =0; i< end; i++){
//            if(arr[i] = s)

        }
        return al;
    }

    public static boolean findRedundantBrackets(String s) {
        // Write your code here.
        boolean bl = false;
        Stack<Character> st = new Stack<>();
        for(int i =0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '('){
                st.push(ch);
            } else if(ch == ')'){
                if(st.size() == 0){
                    return bl;
                } else{
                    while(st.peek() != '('){
                        st.pop();
                    }
                    st.pop();
                }
            }
        }
        if(st.size() == 0){
            bl = true;
            return bl;
        } else{
            return bl;
        }
    }

    public static String infixToPostfix(String exp) {
        // Write your code here

        Stack<String> st = new Stack<>();
        for(int i = 0; i < exp.length(); i++){
            char ch = exp.charAt(i);
            if(ch == '+' || ch == '-' ||ch == '*' || ch == '/'){
                String v2 = st.pop();
                String v1 = st.pop();
                String val = v1+v2+ch;
                st.push(val);
            } else{
                st.push(ch+"");
            }

        }
        return st.pop();
    }

    public static int[] sortArray(int[] arr) {
        int [] ar = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        Stack<Integer> temp = new Stack<>();
        for(int i =0; i < arr.length; i++){
            st.push(arr[i]);
        }
        System.out.println(st);
        ar[0] = arr[0];
        for(int i =0 ; i < arr.length; i++){
            if(ar[i] < st.peek()){
                while (st.peek() < ar[i]){
                    temp.push(st.pop());

                    System.out.println("Stack - > "+temp);
                }
                ar[i] = st.peek();
            }
        }
//        System.out.println(Arrays.toString(ar));

        return ar;
    }

    public static Stack<Integer> pushAtBottom(Stack <Integer> myStack, int x) {

        Stack<Integer> st = new Stack<>();
        while(!myStack.isEmpty()){
            st.push(myStack.pop());
        }
        System.out.println(st);
        myStack.push(x);

        while(!st.isEmpty()){
            myStack.push(st.pop());
        }
        System.out.println(myStack);
        return st;
    }

    public static boolean isValidParenthesis(String s) {
        Stack<Character> stack = new Stack<>();
        for(int i =0 ;i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            } else if (ch == ')'){
                if(stack.size() == 0){
                    return false;
                } else if (stack.peek() != '(') {
                    return false;
                } else{
                    stack.pop();
                }
            } else if (ch == ']'){
                if(stack.size() == 0){
                    return false;
                } else if (stack.peek() != '[') {
                    return false;
                } else{
                    stack.pop();
                }
            } else if (ch == '}'){
                if(stack.size() == 0){
                    return false;
                } else if (stack.peek() != '{') {
                    return false;
                } else{
                    stack.pop();
                }
            }
        }
        if(stack.size() == 0){
            return true;
        } else{
            return false;
        }
    }

    public static void sortStack(Stack<Integer> stack){

        int [] arr = new int[stack.size()];
        int a = stack.size();
        for(int i =0; i < a; i++){
            arr[i] = stack.pop();
        }
        System.out.println(Arrays.toString(arr));

        Arrays.sort(arr);
        for(int i = arr.length-1; i >= 0; i-- ){
            stack.push(arr[i]);
        }
        System.out.println(stack);
    }

    public static void arrayIntoStack(int [] arr){
        Stack<Integer> st = new Stack<>();
        for(int i =0 ; i < arr.length; i++){
            st.push(arr[i]);
        }
        System.out.println(st);
    }

    public static void stackIntoArray(Stack<Integer> stack){
        int [] arr = new int[stack.size()];
        int a = stack.size();
        for(int i =0; i < a; i++){
            System.out.println("size ->> "+stack.size()+" - "+i);
            arr[i] = stack.pop();
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void deleteMiddle(Stack<Integer> inputStack, int N) {

        Stack<Integer> st = new Stack<>();
        if(inputStack.size() %2 == 0){
            int a = inputStack.size()/2;
            for(int i = 1; i <= a-1; i++){
                st.push(inputStack.pop());
            }
            inputStack.pop();
        } else{
            int a = (inputStack.size())/2;
            for(int i = 1; i <= a; i++){
                st.push(inputStack.pop());
            }
            inputStack.pop();
        }
        int b = st.size();
        for(int i = 1; i <= b; i++){
            inputStack.push(st.pop());
        }

        System.out.println(st);
        System.out.println(inputStack);

    }

    public static String removeStars(String s) {
        StringBuilder sb = new StringBuilder();

        //M1
//        Stack<Character> st = new Stack<>();
//        for(int i = s.length()-1; i>= 0; i--){
//            char ch = s.charAt(i);
//            st.push(ch);
//        }
//        Stack<Character> tempSt = new Stack<>();
//        while(st.size() > 0){
//            System.out.println("stack "+st);
//            if(st.peek() != '*'){
//                tempSt.push(st.pop());
//            } else{
//                st.pop();
//                tempSt.pop();
//            }
//            System.out.println("temp "+tempSt);
//        }
//        while(tempSt.size() > 0){
//            st.push(tempSt.pop());
//        }
//        while(st.size() > 0){
//            sb.append(st.pop());
//        }
//
//        System.out.println(sb);

        //M2

        for(int i =0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '*'){
                sb.deleteCharAt(sb.length()-1);
            } else{
                sb.append(ch);
            }
        }
        System.out.println(sb);
        return sb.toString();
    }

    public static void main(String[] args) {

//        int[] arrr = {100,80,60,70,60,75,85};
//        stockSpan(arrr);

//        int[] arr = {2,9,3,8,1,7,12,6,14,4,32,0,7,19,8,12,6};
//        int window = 4;
//        int k = 3;
//        for (int i = 0; i <= arr.length - k; i++) {
//            for (int j = i; j < i + k; j++) {
//                for (int l = 0; l <= j; l++) {
//                    int max = arr[j];
//                    if(max < arr[l]){
//                        max = arr[l];
//                        System.out.print(max);
//                    }
//
//                }
//                System.out.println("*****");
//            }
//            System.out.println(" -- ");
//        }

//        for(int i = 0; i <= arr.length-window; i++){
//            int max = arr[i];
//            for (int j = i; j < i+window; j++){
//                for(int k = i; k < i+window; k++ ){
//                    if(max < arr[k] && j != k){
//                        max = arr[k];
//                    }
//                }
//            }
//            System.out.println(max);
//            System.out.println(" -- ");
//        }


//        int [] arr = {4,5,7,2,3};
//        largestAreaHistogram(arr);

        //second largest area
//        List<Integer> arr = new ArrayList<>();
//        arr.add(1);
//        arr.add(3);
//        arr.add(4);
//        arr.add(5);
//        arr.add(2);
//        secondLargest(arr);

//        int [][] arr = {{0, 1},
//                {1, 0}};
//        celebrityProblem(arr);

        Stack<Integer> st = new Stack<>();
        //83 74 67 49 94 8 11 1
        st.push(83);
        st.push(74);
        st.push(67);
        st.push(49);
        st.push(94);
        st.push(8);
        st.push(11);
        st.push(1);

//        st.push(1);
//        st.push(2);
//        st.push(3);
//        System.out.println("Given Stack ->> "+ st);
//        deleteMiddle(st,7);
        String s = "leet**cod*e";
        removeStars(s);













    }
}
