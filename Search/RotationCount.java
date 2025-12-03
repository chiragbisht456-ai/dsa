package Search;
// the rotation is equal to the the pivot element
// pivot +1

public class RotationCount {

    public static void main(String[] args) {
int [] arr ={4,5,6,7,0,1,2};
    }

    static  int count(int[] arr){
        int pivot = findPivot(arr);
        return  pivot +1 ;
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
