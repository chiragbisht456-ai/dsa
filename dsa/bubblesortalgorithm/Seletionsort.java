package dsa.bubblesortalgorithm;

import java.util.Arrays;

/*
select the largest element and put it in the correct index
4 ,5,1,2,3  put the 5 at the last index

you can put the minimum element and put it in the correct index
so there are n-1 comparison
n-1 , n-2 , n-3 comparison and so ---
so total comparison is  0 n^2
it is not stable
performs well in the small list




 */
public class Seletionsort{
    public static void main ( String [] args ){
            int [] arr ={1,3,5,4,6};
            selectionsort(arr);
        System.out.println(Arrays.toString(arr));


    }






    public static void selectionsort( int  [] arr) {
        int last = 0;
        for (int i = 0; i < arr.length; i++) {
            last = arr.length - i - 1;

            int maxelement = maxelementN(arr, last);
            swap(arr, maxelement, last);
        }
    }



    public static  void swap (int arr[] ,int first , int second){
        int temp = arr[first];
        arr[first] = arr[second] ;
       arr[ second ]= temp ;
    }
    public static int maxelementN(int arr[], int end ){
        int max = 0 ;
        for (int i = 0; i < end; i++) {
            if ( arr[max]< arr[i]){
                max = i ;
            }


        }
        return  max ;






    }


    static  void insertion(int[] arr){
        for(int i =0 ; i<arr.length-1;i++) {
            for (int j = i + 1; j > 0; j--) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                } else {
                    break;

                }

            }


        }}}
