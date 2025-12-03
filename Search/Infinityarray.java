package Search;
// find the  postion of the element in the infinite array
/*



 */


public class Infinityarray {
    public static void main(String[] args) {
        int arr[] = {2,3,4,5 ,6,6,7,8,9,10};
        System.out.println( answer(arr ,4));

    }
    static int answer (int [] arr , int target){
        // first find the range
        // first start eith a box of size 2
        int start = 0;
        int end = 1;

        // it should be lie in this range
        while (target > arr[end]){
            int   temp  = end+1 ; // this is my new start
             end =  end +( end - start +1)*2 ;              // (newstart)*2 +1 ;
             start =  temp ;


        }
      return binserch(arr ,target , start  ,end );

    }

    static int binserch(int arr[], int target, int start , int  end ) {

        while (start <= end) {
            // mid =(s+e)/2 might be s + e exccedd the range of the integer
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) {
                end = mid - 1;

            } else if (target > arr[mid]) {
                start = mid + 1;

            } else {
                return mid;
            }
        }

        return -1;

    }
}
