package Search;

public class Orderagnosticbs {
    public static void main(String[] args) {

    }
    static int abc (int[] arr, int target){

        // to find whether the array is sorted or not

        int start = 0;
        int end = arr.length -1;

        boolean isasc  = arr[start] < arr[end];




        while (start<=end){
            // mid =(s+e)/2 might be s + e exccedd the range of the integer
            int mid = start+ (end -start)/2 ;

            if(arr[mid]== target){
                return mid;
            }

if(isasc){
    if (target < arr[mid]){
        end = mid -1;

    } else if (target > arr[mid]) {
        start = mid +1;


    }}  else {

    if (target >arr[mid]){
        end = mid -1;

    } else if (target < arr[mid]) {
        start = mid +1;


    }
}
        }

        return -1;

    }
}
