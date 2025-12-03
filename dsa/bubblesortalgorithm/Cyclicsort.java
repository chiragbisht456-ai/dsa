package dsa.bubblesortalgorithm;

import java.util.Arrays;

/*
when given no from range 1 to N use cyclic sort
after sorting
index = value -1 ;
3 should be at the 2 index
now we have to swap
2n-1 ----->0{N}
3,4,2,1,4
corrcect = 2 index
2!= 3
 */
public class Cyclicsort {
    public static void main(String[] args) {
        int [] arr = {3, 3,4,5,2,1};
        cyclicsort(arr);
        System.out.println(
                Arrays.toString(arr)
        );
    }
    public static void swap(int [] arr, int first , int second)
    {
        int temp = arr[first];
        arr[first]= arr[second] ;
        arr[second]= temp ;

    }

    public static void cyclicsort(int [] arr){
        int i = 0;
        while(i<arr.length){
            int correct  = arr[i] -1; // this is only saving the value
            if(arr[i]!=arr[correct])
            {
           swap(arr, i , correct);
            }else{
                i++;
            }
        }
    }
}
