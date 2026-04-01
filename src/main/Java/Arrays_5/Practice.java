package Arrays_5;


import java.util.*;
import java.util.Arrays;

public class Practice { //124689
//    public static void swap(int [] arr, int i, int j){
//        int temp = arr[i];
//        arr[i] = arr[j];
//        arr[j] = temp;
//    }
//    public static void main(String[] args) {
//        int [] arr = {10, 20,30,40,50};
//        swap(arr,0,3);
//        System.out.println(Arrays.toString(arr));
//
//    }

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr = new int[a];
//        for(int i =0; i < a; i++){
//            arr[i] = sc.nextInt();
//        }
//        int max = arr[0];
//        int min = arr[0];
//        int span = 0;
//        for(int i =0 ; i < arr.length;i++){
//            if(arr[i] > max){
//                max = arr[i];
//            } else if (arr[i] < min) {
//                min = arr[i];
//            }
//            span = max-min;
//        }
//        System.out.println(Arrays.toString(arr));
//        System.out.println(span);
//    }

//    public static Integer find(int [] arr,int a){
//        for(int i = 0; i < arr.length; i++){
//            if(a == arr[i]){
////                System.out.println("Elements at " + i + " index");
//            }
//        }
//        return 1;
//    }

    public static int searchInsertPosition(int[] arr, int target) {
        int idx = 0;

        if (arr.length == 1) {
            if (target > arr[0]) {
                idx = 1;
            } else {
                idx = 0;
            }
        } else {
            for (int i = 1; i < arr.length; i++) {
                if (target == arr[i] || target == arr[i - 1]) {
                    idx = i - 1;
                    System.out.println("--");
                } else if (target < arr[i] && target > arr[i - 1]) {
                    idx = i;
                } else if (target > arr[arr.length - 1]) {
                    idx = arr.length;
                }
            }
        }
        return idx;
    }

    public static int[] plusOne(int[] arr) {
        ArrayList<Integer> al = new ArrayList<>();
        for (int j : arr) {
            al.add(j);
        }
        int a = arr[arr.length - 1] += 1;


        return arr;
    }

    public static int majorityElement(int[] arr, int size) {

        int[] na = new int[size];
        int half = size / 2;
        for (int i = 0; i < arr.length - 2; i++) {
            int count = 0;
            if (arr[i] == arr[i + 1]) {
                count++;
            }
            System.out.println(count);
//            if(count >= size){
//                return arr[i];
//            }
        }
        System.out.println(Arrays.toString(na));
        return -1;

    }

    public static void secondLargest(int[] arr) {
//        ArrayList<Integer> al = new ArrayList<>();
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);
        int secondmax = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (secondmax <= arr[i] && arr[i] != max) {
                secondmax = arr[i];
                System.out.println("--");

            }
        }
//        System.out.println(al);
        System.out.println("Second Largest Element -> " + secondmax);
    }

    public static int duplicateNumber(int[] arr) {
        //Your code goes here
        int element = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    element = arr[j];
                    break;
                }
            }
        }
        return element;
    }

    public static void swapAlternative(int[] arr) {
        for (int i = 0; i <= arr.length - 2; i++) {
            int temp = arr[i + 1];
            arr[i + 1] = arr[i];
            arr[i] = temp;
            i++;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static int findUnique(int[] arr) {
        //Your code goes here
        int elem = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
//                    break;
                } else {

                    elem = arr[i];
                }
            }
        }
        System.out.println(elem);
        return elem;
    }

    public static void reverseArray(ArrayList<Integer> arr, int m) {
        //reverse array from mth index
        int st = m + 1;
        int end = arr.size() - 1;
        while (st < end) {
//            int temp = arr.get(end);
//            int a = arr.get(st);
//            arr.set(end, a);
//            arr.set(st, temp);

            Collections.swap(arr, st, end);
            st++;
            end--;
        }
        System.out.println(arr);

    }

    public static int[] getProductArrayExceptSelf(int[] arr) {
        int[] na = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            long prd = 1;
            for (int j = 0; j < arr.length; j++) {
                if (i != j) {
                    prd *= arr[j];
                }
            }
            na[i] = (int) prd;
        }
        System.out.println(Arrays.toString(na));
        return na;
    }

    public static int binarySearch(int[] nums, int target) {
        int st = 0;
        int end = nums.length - 1;
        while (st <= end) {
            int mid = (st + end) / 2;

            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                st = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static int magicIndex(ArrayList<Integer> arr, int n) {

        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == i) {
                return i;
            }
        }
        return -1;

    }

    public static ArrayList<Integer> findLeaders(ArrayList<Integer> elements, int n) {
        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < elements.size() - 1; i++) {
            for (int j = i; j < elements.size() - 1; j++) {
                if (elements.get(i) < elements.get(j)) {
                    al.add(elements.get(j));
                }
            }
        }
        al.add(elements.get(elements.size() - 1));
        System.out.println(al);
        return al;

    }

    public static int specialSum(ArrayList<Integer> arr, int n) {
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr.get(i);
        }
        System.out.println(sum);
        int a = 0;
        if (sum >= 10) {
            while (sum != 0) {
                int rem = sum % 10;
                a += rem;
                sum /= 10;
            }
            return a;
        } else {
            return sum;
        }

    }

    public static int findDuplicate(ArrayList<Integer> arr, int n) {
        // Write your code here.


        int element = 0;
        for (int i = 0; i < arr.size(); i++) {
            int count = 0;
            for (int j = i + 1; j < arr.size(); j++) {
                if (arr.get(i) == arr.get(j)) {
                    element = arr.get(i);
                    break;
                }
            }
        }
        return element;

    }

    public static int findSum(int arr[]) {
        int sum = 0;

        for (int el : arr) {
            if (el % 2 == 0 || el % 3 == 0) {
                sum += el;
            }
        }
        System.out.println(sum);
        return sum;
    }

    public static void pushZerosAtEnd(ArrayList<Integer> arr) {
//        int i =0;
//        int j = arr.size()-1;
//        while(i < j){
//            if(arr.get(i) == 0 ){
////                int temp = arr.get(i);
//                int a = arr.get(i);
//                int b = arr.get(j);
//                arr.set(j,a);
//                arr.set(i,b);
//                j--;
//            }
//            i++;
//        }
//        System.out.println(arr);

        for (int i = 0; i < arr.size(); i++) {

            for (int j = i; j < arr.size(); j++) {

                if (arr.get(i) == 0) {
                    int a = arr.get(i);
                    int b = arr.get(j);
                    arr.set(j, a);
                    arr.set(i, b);
                }
            }
        }


        System.out.println(arr);
    }

    public static int count(int[] arr, int n, int x) {
        //Your code goes here
//        int count = 0;
//        int li = 0;
//        int ri = n-1;
//        while (li <= ri){
//            if(arr[li] != x){
//                System.out.println(li + ", "+ arr[li] + " , "+count);
//                li++;
//            } else if (arr[li] == x && li != ri) {
//                count++;
//                System.out.println(li + ", "+ arr[li] + " , "+count);
//                li++;
//            }
//            if (arr[ri] != x){
//                System.out.println(ri + ", "+ arr[ri] + " , "+count);
//                ri--;
//            }
//            else if (arr[ri] == x) {
//                count++;
//                System.out.println(ri + ", "+ arr[ri] + " , "+count);
//                ri--;
//
//            }
//        }
//        return count;
        int count = 0;
        int li = 0;
        int ri = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                li = i;
                break;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] == x) {
                ri = i;
                break;
            }
        }

//        System.out.println(li);
//        System.out.println(ri);

        return count + 1;
    }

    public static int getFourthLargest(int[] arr) {
        // Your code goes here
        int elem = 0;
        Arrays.sort(arr);
        if (arr.length <= 4) {
            return arr[0];
        } else if (arr.length >= 5) {

            return arr[arr.length - 5];

        } else {
            return -2147483648;
        }
    }

    public static int[] nextGreaterElement(int[] arr, int n) {
        // Write your code here.
        int[] na = new int[n];
        Stack<Integer> st = new Stack<>();
        na[n - 1] = -1;
        st.push(arr[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            st.push(arr[i]);
            if (arr[i] < st.peek()) {
                arr[i] = st.peek();
            } else if (arr[i] > st.peek()) {

            }
        }


        return na;
    }

    public static String decodeString(String s) {
        String str = "";
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            stack.push(ch);
            if (ch == '[' || ch == ']') {
            } else {
                str += stack.pop();
            }
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int cnt = 0;
            if (ch >= '0' && ch <= 9) {

            }
        }

        System.out.println("Stack ->> " + stack);
        System.out.println("String ->> " + str);
        return str;
    }

    public static String reverseString(String str) {
        String[] s = str.split(" ");
        StringBuilder st = new StringBuilder();
        System.out.println(Arrays.toString(s));
        System.out.println("New array -> " + s.length);

        for (int i = 0; i < str.length(); i++) {
            s = str.split(" ");
        }
        System.out.println(Arrays.toString(s));
        System.out.println("Size -> " + s.length);
        int li = 0;
        int ri = s.length - 1;
        while (li < ri) {
            String temp = s[li];
            s[li] = s[ri];
            s[ri] = temp;
            li++;
            ri--;
        }
        for (int i = 0; i < s.length; i++) {
            if (i != s.length - 1) {

                st.append(s[i] + "-");
            } else {
                st.append(s[i] + "");

            }
        }
        System.out.println(Arrays.toString(s));
        System.out.println(st);
        return st.toString();
    }

    public static void sortArray(ArrayList<Integer> arr, int n) {
        // Write Your Code Here.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr.get(i) > arr.get(j)) {
                    int a = arr.get(i);
                    int b = arr.get(j);
                    arr.set(j, a);
                    arr.set(i, b);
                }
            }
        }
        System.out.println(arr);
    }

    public static int lengthOfLongestSubarray(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int cnt = 0;
                for (int k = i; k <= j; k++) {
                    cnt += arr[k];
                    if (cnt == 0) {
                        System.out.print("Sum is 0 -> ");
                    }

                }
//                System.out.println(cnt);
            }
        }

        return count;
    }

    public static int findSecondLargest(int n, int[] arr) {
        // Write your code here.

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        Arrays.sort(arr);
        pq.add(arr[0]);
        for (int val : arr) {
            if (pq.peek() != val)
                pq.add(val);

        }
        System.out.println(pq);
        if (pq.size() <= 1) {
            return -1;
        } else {
            pq.remove();
            System.out.println(pq.remove());
            return pq.remove();

        }
    }

    public static int minSwaps(int[] arr) {
        int count = 0;
        int li = 0;
        int ri = arr.length - 1;
        while (li < ri) {
            if (arr[li] > arr[ri]) {
                int temp = arr[li];
                arr[li] = arr[ri];
                arr[ri] = temp;
            }
            li++;
            ri--;
        }
        System.out.println(Arrays.toString(arr));
        return count;

    }

    public static int weightOfLastStone(int arr[]) {

        Stack<Integer> stack = new Stack<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            stack.push(arr[i]);
        }
        System.out.println(stack);
        while (stack.size() != 0 && stack.size() >= 2) {

            int a1 = stack.pop();
            System.out.println("a1 ->> " + a1);
            int a2 = stack.pop();
            System.out.println("a2 ->> " + a2);
            if (a1 == a2 && stack.size() > 1) {
            } else {

                int res = Math.abs(a1 - a2);
                System.out.println("res ->> " + res);
                stack.push(res);
            }
        }
        System.out.println("Final Result ->> " + stack.pop());
        return stack.pop();

//        return 1;
    }

    public static List<int[]> pairSum(int[] arr, int s) {
        // Write your code here.
        List<int[]> li = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if ((arr[i] + arr[j]) == s) {
//                    li.add(arr[i]);
                }
            }

        }
        return li;
    }

    public static int majorityElement(int[] nums) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int num : nums) {
            if (hm.containsKey(num)) {
                int of = hm.get(num);
                int nf = of + 1;
                hm.put(num, nf);
            } else {
                hm.put(num, 1);
            }
        }

        int max = nums[0];
        System.out.println("Max " + max);
        System.out.println(hm);
        for (int val : hm.keySet()) {
            if (hm.get(val) >= hm.get(max)) {
                System.out.println(hm.get(val) + " -- " + max);
                max = val;
//                System.out.println("--");
            }
        }
        System.out.println("Maximum occurring element ->>  " + max + "  frequency  " + hm.get(max));
        return max;

    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] arr = new int[m + n];
        for (int i = 0; i < m; i++) {
            pq.add(nums1[i]);
        }
        for (int i = 0; i < n; i++) {
            pq.add(nums2[i]);
        }
        System.out.println(pq);
        int j = 0;
        while (!pq.isEmpty()) {
            arr[j] = pq.remove();
            j++;
        }
        System.out.println(Arrays.toString(arr));

    }

    public static int addDigits(int num) {
        int digit = 0;
        if (num < 10) {
            return digit;
        }

        if (num > 10) {
            while (num > 0) {
                int rem = num % 10;
                digit += rem;
                num /= 10;
            }

        } else {
            while (num > 0) {
                int rem = num % 10;
                digit += rem;
                num /= 10;
            }
        }
        num = digit;

        addDigits(num);
        System.out.println("Num -> " + num);
        return num;

    }

    public static boolean containsDuplicate(int[] nums) {
        HashMap<Integer, Boolean> hm = new HashMap<>();
        for (int val : nums) {
            if (hm.containsKey(val)) {
                hm.put(val, false);
            } else {
                hm.put(val, true);
            }
        }
        System.out.println(hm);
        for (int val : nums) {
            if (!hm.get(val)) {
                return false;
            }
        }
//        if(hm.get())
        return true;

    }

    public static int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int temp = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == 1 && nums[i - 1] == 1) {
                max++;
//                if(temp)
            } else {
                max = 0;
            }
        }
        System.out.println(max);
        return max;

    }

    public int findPeakElement(int[] nums) {
        int a = 0;
        int ma = nums[0];
        int b = 0;
        int mb = nums[nums.length - 1];
        int mid = nums.length / 2;
        for (int i = 0; i < mid; i++) {
            if (nums[i] > ma) {
                ma = nums[i];
                a = i;
            }
        }
        for (int i = mid; i < nums.length; i++) {
            if (nums[i] > mb) {
                mb = nums[i];
                b = i;
            }
        }
        if (ma > mb) {
            return a;
        } else {
            return b;
        }

    }

    public static int removeDuplicates(int[] arr, int n) {
        // Write your code here.
        Set<Integer> st = new HashSet<>();
        for (int i : arr) {
            st.add(i);
        }
        System.out.println(st);
        System.out.println(st.size());
        return 0;
    }

    public static ArrayList<Integer> findArrayIntersection(ArrayList<Integer> arr1, int n, ArrayList<Integer> arr2, int m) {

        ArrayList<Integer> al = new ArrayList<>();
        int[] arr = new int[2];
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < n; i++) {
            hm.put(arr1.get(i), hm.getOrDefault(arr1.get(i), 0) + 1);
        }
        for (int i = 0; i < m; i++) {
            if (hm.containsKey(arr2.get(i))) {
                al.add(arr2.get(i));
                int of = hm.get(arr2.get(i));
                int nf = of - 1;
                hm.put(arr1.get(i), nf);
            }
        }
        System.out.println(hm);
        return al;
    }

    public static double findMaxAverage(int[] nums, int k) {

        double avg = 0.0;
        double ans = 0.0;

        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        return avg;

    }

    public static int[] rearrangeArray(int[] nums) {
        int[] arr = new int[nums.length];
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        for (int el : nums) {
            if (el < 0) {
                neg.add(el);
            } else {
                pos.add(el);
            }
        }
        System.out.println(pos);
        System.out.println(neg);
        int i = 0;
        int j = 0;
        int idx = 0;

        while (i < pos.size() && j < neg.size()) {
            if (idx % 2 == 0) {
                arr[idx] = pos.get(i);
//                System.out.println(idx + "->" +pos.get(i));
                i++;
            } else {
                arr[idx] = neg.get(j);
//                System.out.println(idx + "->" +neg.get(j));
                j++;
            }
            idx++;
        }
        while (i < pos.size()) {
            arr[idx] = pos.get(i);
            i++;
        }

        while (j < neg.size()) {
            arr[idx] = neg.get(j);
            j++;
        }
        System.out.println(Arrays.toString(arr));
        return arr;
    }

    public static void rearrange(int[] arr) {
        ArrayList<Integer> positive = new ArrayList<>();
        ArrayList<Integer> negative = new ArrayList<>();

        // Separate positive and negative numbers
        for (int num : arr) {
            if (num >= 0) {
                positive.add(num);
            } else {
                negative.add(num);
            }
        }

        int i = 0, posIndex = 0, negIndex = 0;

        // Rearrange by alternating negative and positive numbers
        while (posIndex < positive.size() && negIndex < negative.size()) {
            if (i % 2 != 0) {
                arr[i] = negative.get(negIndex++);
            } else {
                arr[i] = positive.get(posIndex++);
            }
            i++;
        }

        // Add remaining positive numbers
        while (posIndex < positive.size()) {
            arr[i++] = positive.get(posIndex++);
        }

        // Add remaining negative numbers
        while (negIndex < negative.size()) {
            arr[i++] = negative.get(negIndex++);
        }
        System.out.println(Arrays.toString(arr));
    }

    public static ArrayList<Integer> findUnion(int arr1[], int arr2[], int n, int m) {
        ArrayList<Integer> al = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int el : arr1){
            set.add(el);
        }
        for(int el : arr2){
            set.add(el);
        }
        for(int el : set){
            al.add(el);
        }
        System.out.println(set);
        System.out.println(al);

        Collections.sort(al);
        return al;
    }

    public static int print2largest(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int el:arr){
            pq.add(el);
        }
        pq.remove();
        return pq.peek();
    }



    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int[] arr = new int[a];
//
//        for(int i =0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        int element = sc.nextInt();
//        int temp = -1;
//        System.out.println(Arrays.toString(arr));
//        for(int i = 0 ; i < arr.length; i++) {
//            if (arr[i] == element) {
//                temp = i;
//                break;
//            }
//        }
//        System.out.println(temp);

//        Scanner sc = new Scanner(System.in);
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int[] arr = new int[a];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//
//        int min = arr[0];
//        int max = arr[0];
//
//        //5 4 7 1 6
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] < min) {
//                min = arr[i];
//            }
//            if (arr[i] > max) {
//                max = arr[i];
//            }
//
//        }
//        System.out.println("Max " + max);
//        System.out.println("Min " + min);
//
//        System.out.println("Span " + (max - min));
//
//
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int [] arr1 = new int[a];
//        for(int i = 0 ; i < arr1.length; i++){
//            arr1[i] = sc.nextInt();
//        }
//        find(arr1,5);
        //126
//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int[] arr = new int[a];
//        int [] revArr = new int[a];
//
//        for(int i =0; i < arr.length; i++){
//            arr[i] = sc.nextInt();
//        }
//        System.out.println(Arrays.toString(arr));
//
//        for(int i =0; i < arr.length; i++){
//            revArr[i] = arr[arr.length-1-i];
//        }
//        System.out.println(Arrays.toString(revArr));
//        int[] arr = {1,2,3,4,5};
//        for(int i =0; i < arr.length;i++){
//            for(int j = i; j < arr.length; j++){
//                for(int k = i; k <=j;k++){
//                    System.out.print(arr[k]);
//                }
//                System.out.println();
//            }
//
//        }

        //summation of two arrays of same length

//        int[] a1 = {1, 2, 3, 4, 5};
//        int[] a2 = {9, 8, 9, 8, 9};
//        int[] ar3 = new int[a1.length > a2.length ? a1.length : a2.length];
//        int d = 0;
//        int c = 0;
//        for(int i = ar3.length-1; i >=0; i--){
//            d = a1[i] - a2[i]+c;
//            c = d/10;
//            d = d%10;
//            ar3[i] = d;
//            System.out.println(d);
//        }
//        System.out.println(Arrays.toString(ar3));

//        int[] a1 = {1,7,8,9};
//        int[] a2= {3,4,5,5,5};
//        int[] a3 = new int[a1.length>a2.length? a1.length : a2.length];
//        int aa1 = a1.length-1;
//        int aa2 = a2.length-1;
//        int aa3 = a3.length-1;
//        int c = 0;
//        while(aa3 >= 0){
//            int d = 0;
//            if (aa1 >= 0){
//                d += a1[aa1];
//            }
//            if(aa2 >= 0){
//                d += a2[aa2];
//            }
//
//            d += c;
//            System.out.print(d);
//            System.out.println();
//            c = d/10;
//            d = d%10;
//            a3[aa3] = d;
//
//            aa1--;
//            aa2--;
//            aa3--;
//        }
//        System.out.println(Arrays.toString(a3));


//        int[] a1 = {9,8,7,6};
//        int[] a2 = {8,7,6,9,5};
//        int a = a1.length-1;
//        int b = a2.length-1;
//        int[] a3 = new int[a1.length> a2.length? a1.length: a2.length];
//        int c = a3.length-1;
//        int carry = 0;
//        System.out.println(c);
//        while(c >=0){
//            int d = 0;
//            if(a >= 0){
//                d += a1[a];
//            }
//            if(b>=0){
//                d += a2[b];
//            }
//            d+= carry;
//            carry = d/10;
//            d = d%10;
//            System.out.print(d);
//            System.out.println();
//            a3[c] = d;
//
//            c--;
//            a--;
//            b--;
//        }
//        System.out.println(Arrays.toString(a3));


//

//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        for(int i =1; i <= a;i++){
//            for(int j = a; j >=i;j--){
//                System.out.print(j);
//            }
//            System.out.println();
//
//        }

//        int [] ar1 = {1,2,3,0,4};
//        int [] ar2 = new int[ar1.length];
//        for(int i = 0; i < ar1.length; i++){
//            int value = ar1[i];
//            ar2[value] = i;
//        }
//        System.out.println(Arrays.toString(ar1));
//        System.out.println(Arrays.toString(ar2));
//        int[] arr = {1,3,5,6};
//        int re = searchInsertPosition(arr, 5);
//        System.out.println(re);

//        int[] arr = {1, 2, 3};
//        int[] res = plusOne(arr);
//        System.out.println(Arrays.toString(res));

//        int [] ar = {2, 0, 4, 1 ,3, 0, 28};
        int[] ar = {3, -2, 1, -2, 1};
        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < ar.length; i++) {
            al.add(ar[i]);
        }
//        int a = findDuplicate(al, 7);
//        System.out.println(a);

//        int[] arr = {1, 1, 1, 2, 2, 2, 3, 3, 3, 100};

//        int [] arr = {8, 8, 8 ,8 ,8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};

//        int[] arr = {60, 37, 6, 100, 76, 47, 25, 69, 10, 8, 90, 5, 20, 87, 55, 15, 14, 72, 32, 22, 34, 42, 4, 38, 27, 85, 88, 65, 89, 35};


//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18};
//        pushZerosAtEnd(al);
//        String str = "3[bc]2[ds]";
//        decodeString(str);
        String s = "Welcome to Coding Ninjas";
//        reverseString(s);
//        sortArray(al,7)
//        lengthOfLongestSubarray(ar);
//        getProductArrayExceptSelf(arr);
//        weightOfLastStone(arr);

//    int[] arr1 = {1, 2, 5};
//    int[] arr2 = {2, 4, 6, 7};
//    merge(arr1, 3, arr2, 4);

//    int [] arr = {0,0,1,1,1,2,2,3,3,4};
//    removeDuplicates(arr,3);

//    findSecondLargest(8, arr);

//    int [] arr = {1};
//    System.out.println(searchInsertPosition(arr,2));
//    addDigits(38);
        int[] arr = {3, 1, -2, -5, 2, -4};
//    containsDuplicate(arr);
//    findMaxConsecutiveOnes(arr);

//    removeDuplicates(arr,10);
//    findArrayIntersection(arr);
//        rearrangeArray(arr);
//           rearrange(arr);
        findUnion(ar, arr, 5 , 6);
    }

}
