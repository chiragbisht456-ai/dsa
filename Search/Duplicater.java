package Search;

public class Duplicater {
    public static void main(String[] args) {

    }
    static  public int search(int[] nums, int target) {
        int pivot = findPivot(nums);
        // if you have not find the pivot element then the array is not rotated
        if (pivot == -1) {
            // just do normal binary search
            return binserch(nums, target, 0 ,nums.length -1);
        }

        // if pivot is found means you found 2 ascending array


        if (nums[pivot] == target) {
            return pivot;
        }
        if ( target >= nums[0]){// target is greater than start
            return binserch(nums ,target, 0 , pivot-1 );
        }

        return binserch( nums , target ,pivot+1  , nums.length-1);


    }


    static int binserch(int arr[] , int target , int start , int end){

        while (start<=end){
            // mid =(s+e)/2 might be s + e exccedd the range of the integer
            int mid = start+ (end -start)/2 ;
            if (target < arr[mid]){
                end = mid -1;

            } else if (target > arr[mid]) {
                start = mid +1;

            }
            else {
                return mid ;
            }
        }

        return -1;

    }



    static int findPivot(int [] arr){
        int start = 0;
        int end = arr.length -1;
        while (start < end){
            int mid = start +(end -start )/2;
            if (arr[mid] > arr[mid +1]){
                return mid;
            }
            if( mid < end && arr[end]< arr[mid -1]){
                return  mid -1;

            }
            if (mid>start && arr[start] > arr[mid]){
                end = mid -1 ;

            }
            if ( end > mid ){
                start = mid +1;
            }
            if(arr[mid]==arr[start] && arr[mid] == arr[end]){
                if(arr[start] > arr[mid]){
                    return start;
                }

                start++;

                if( arr[mid]< arr[mid -1]){
                    return end -1;
                }
                end--;

            }
        }
        return -1;

    }
}
