package Search;
/*
  last element will becomen the first element ,
  basically we are reversing the array
  so by approch number one find the pivot in the array
  pivot is where your last number is ascending
  3,4,5,6,7,0,1,2
  7 is the poivot
  find the pivot
  search in first half  if not        then jump to the next half

  only 7,0 is desending when you find that mid > mid +1


  if (mid -1) > mid

  algo sorted array
  if the middle element is pivot so check it by descendig order

  if the start>  mid element
   4 5  6 3 2 1 0
start = 4     ,, mid = 3                  2 1 0 will be smaller than this
so we are finding the largest element
start = 0 AND END = MID-1
  start element is smaeller than middle element
  3,4,5,6,2,
  mid =5
  start = mid+1 ;
target > start

 */
public class Rotatedarray {
    public static void main(String[] args) {
        int [ ] arr  ={4,5,5,7,0,1,2};
        System.out.println(findPivot(arr));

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
            if( mid < end && arr[mid]< arr[mid -1]){
                    return  mid -1;

            }
            if (mid>start && arr[start] >= arr[mid]){
                end = mid -1 ;

            }
            if ( end > mid ){
                start = mid +1;
            }
        }
        return -1;

    }

}
