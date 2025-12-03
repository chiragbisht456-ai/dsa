package dsa;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Searchinarray {
    public static void main(String[] args) {
        int[][] arr = { {2,3,4},
            {2,3,45},{
             2,34,43}
        };
int target = 45;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans)); // print result as [row, col]
        System.out.println(max(arr));
    }
    static int[] search(int [][] arr ,int target ){
        for (int row =0 ; row<arr.length;row++){
            for(int col =0 ; col <arr[row].length ;col++){
                if(arr[row][col]== target){
                    return new int[] {row, col};
                }
            }
        }
        return new int[]{-1,-1};
    }
    static int  max (int arr [] [] ) {
        int max = Integer.MIN_VALUE;
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] > max) {
                    max = arr[row][col];
                }


            }
        }
        return max;
    }}