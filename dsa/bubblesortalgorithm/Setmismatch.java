package dsa.bubblesortalgorithm;

import java.util.ArrayList;
import java.util.List;

public class Setmismatch {

    public static void main(String[] args) {
     int [] arr  = { 1,2,2,4};
        System.out.println( cyclicsort(arr));



    }
    public static void swap(int [] arr, int first , int second)
    {
        int temp = arr[first];
        arr[first]= arr[second] ;
        arr[second]= temp ;

    }

    public static List<Integer> cyclicsort(int [] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1; // this is only saving the value
            if (arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }

        }
        List<Integer> ans = new ArrayList<>();
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index + 1) {
                ans.add(arr[index] );
                ans.add(index +1);
            }

        }
        return ans;

    }

}
