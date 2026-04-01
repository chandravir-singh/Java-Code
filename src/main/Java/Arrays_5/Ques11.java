package Arrays_5;

public class Ques11 {

    public static void binary(int [] arr, int data){
        int low = 0;
        int high = arr.length -1;
        while(low <= high){
            int mid = (low+high)/2;

            if(data < arr[mid]){
                high = mid - 1;
            } else if (data > arr[mid]) {
                low = mid +1;


            } else{
                System.out.println(mid);
                return;
            }
        }
        System.out.println(-1);
    }

    public static int search(int[] nums, int target) {
        int result = 0;
        int i =0;
        int j = nums.length-1;
        while(i <= j){
            int mid = (i+j)/2;
//            System.out.println(mid);

            if(target < nums[mid]){
                j = mid-1;
            } else if(target > nums[mid]){
                i = mid+1;
            }else{
//                return mid;
                result = mid;
                return result;

            }
        }

        return -1;


    }

    public static void main(String[] args) {

        //binary search in an arrays
        //for using BS array should be sorted
        int [] arr = {2,5,8};
        int data = 9;

//        int start = 0;
//        int end = arr.length-1;
//
//        while(start <= end){
//            int middle = (start+end)/2;
//            if(data > arr[middle]){
//                start = middle+1;
//            } else if (data < arr[middle]) {
//                end = middle-1;
//            }else{
//                System.out.println(middle);
////                break;
//                return;
//            }
//
//        }
//        System.out.println(-1);

//        binary(arr, data);
        int re = search(arr, data);
        System.out.println(re);
        binary(arr,data);


    }
}
