package dsa.bubblesortalgorithm;

import java.util.ArrayList;
import java.util.List;

public class Missingarray {
    public static void main(String[] args) {
        int [] arr ={1,2,3,4,3,2,8,7};
        System.out.println(cyclicsort(arr));

    }
// FINDING THE MISSING NUMBER





    public static void swap(int [] arr, int first , int second)
    {
        int temp = arr[first];
        arr[first]= arr[second] ;
        arr[second]= temp ;

    }

    public static List<Integer> cyclicsort(int [] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i]-1; // this is only saving the value
            if (arr[i] != arr[correct]) {
                swap(arr, i, correct);
            } else {
                i++;
            }

        }
        List<Integer> ans = new ArrayList<>();
        for (int index = 0; index <arr.length ; index++) {
           if(arr[index]!= index+1){
               ans.add(index+1);
           }

        }
        return ans ;

    }
}
