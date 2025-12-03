package Search;
/*
so  to find the target element in the mountain array
first find the peak element then search in the asc array
if not found search in the descending array
 */
public class Searchinmountain {
    public static void main(String[] args) {

    }


public static  int search (int [] arr , int target){

        int peak =peakIndexInMountainArray( arr);
        int firsttry =  abc(arr , target, 0, peak );
        if (firsttry!= -1){
            return firsttry;
        }else {
            return  abc(arr ,target , peak+1 , arr.length -1 );
        }


}




  public static int abc (int[] arr, int target , int start , int end){

        // to find whether the array is sorted or not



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


    public  static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {   // strictly less, not <=
            int mid = start + (end - start) / 2;

            if (arr[mid] > arr[mid + 1]) {
                // You are in the descending part of the array
                // mid could be the peak, so move end = mid
                end = mid;
            } else {
                // You are in the ascending part
                // mid+1 is guaranteed to be greater than mid
                start = mid + 1;
            }
        }

        // At the end, start == end, both pointing to the peak index
        return start;
    }


}
