package dsa.bubblesortalgorithm;

import java.util.Arrays;

/*
so the bubble sort is a comparsion method
in every step you are comparing the adajacent element
so we are dealing with the parse
you are just swappping a thing
so the largest array from each parse it comimg to the last
 it is also called as sinking sort and excahange sort
 complexity of the bubble sort
 no of comparison that has been made
 o(1) no extra space is required
 you dont have to make a new array
 worst case O(n^2} array sorted in opposite  ordder
 when the j never pass this means that the array is sorted

 */
public class Main {
public static void main (String [] args){
int [] arr ={ 1,2,3 ,4,5,6};
    System.out.println(Arrays.toString(arr));
}
static void bubblesort(int [] arr){
    boolean swapped;
    for (int i = 0; i <arr.length ; i++) {
        // max item will at the last ib
             swapped = false;
        for (int j = 1; j < arr.length-1; j++) {
             if (arr[j]< arr[j-1]){
                 int temp = arr[j];
                 arr[j] = arr[j-1];
                 arr[j-1] = temp;
                 swapped = true;

             }
        }
        if( swapped== false){
            break;
        }
    }
}



}
