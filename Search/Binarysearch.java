package Search;
/*
 the searching means to sort the array in the ascending and the
 descending order
 bascially we have to found the key that is given to us
 find the middle element
 we are implementing on the sorted array
 check if the target element is on the rigght of the middle element or on the left side of the
find the max number of element
number of comparison inthe worst case is logN
orcce+.

 */

public class Binarysearch {
    public static void main(String[] args) {


        int arr[] ={2,34,5,56,5,5677,5675,55,4};
        int target = 67;
        int ans = binserch(arr ,target);
        System.out.println(ans);

    }

    // return the index
    static int binserch(int arr[] , int target){
        int start = 0;
        int end = arr.length -1;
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

}
