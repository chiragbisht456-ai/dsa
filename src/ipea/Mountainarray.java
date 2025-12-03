package src.ipea;

/*
we have to find the peak in the mountain array


 we are adding the two array one is increasing and the other
 oen is decresing
 so there are only two sides
  in the decending side  mid > mid +1
  e = mid
  and vise versa
   when will the loop will break
   start and end will point to the largest number



 */
public class Mountainarray {
    public static void main(String[] args) {

    }
    public int peakIndexInMountainArray(int arr[] , int target){
        int start = 0;
        int end = arr.length -1;
        while (start<=end){
            // mid =(s+e)/2 might be s + e exccedd the range of the integer
            int mid = start+ (end -start)/2 ;
            if (arr[mid] > arr[mid +1]){
                /*
                you are in the descending part of the array
                this may be your ans but look at the left
                this is why end != mid -1
                 */
                end = mid ;
            } else{
                // else youa re in the asending oder
                // end [ mid+1 ] element is greator than mid element

                start = mid + 1;
            }
        }

// in the end start == end and pointing to the largest number beecause it ponint to the largest elemnent
        // at the every point of start and end they have best posssible ans till that if we saying onl=y one reaming at the end then it the highest
        return start ; // return start and end as both are equal

    }

}
