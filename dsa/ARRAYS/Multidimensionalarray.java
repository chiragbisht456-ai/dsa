package dsa.ARRAYS;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.Scanner;

public class Multidimensionalarray {
    public static void main(String[] args) {


        int[][] arr = new int[3][3];
        Scanner in = new Scanner(System.in);
        /*
        int [][] arr = {
        (1,2,4),
        (2,3,4),
        (2,3,4)}
imagine this as an array inside array so the first row is a array
the second one is also an array
third is also an array
for the higher dimesion you can do this in python
arr[1]= [1,2,4] arr[1][3] ===>   4
         */
        int[][] arr2 = {
                {1, 2, 3},
                {2, 3},
                {3, 4, 5}
        };
        int k = arr.length;
        System.out.println(k);

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = in.nextInt();


            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].length);
            for (int j = 0; j < arr[i].length; j++) {
                System.out.println(arr[i][j]);


            }
            System.out.println();

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }


        for (int[] aa : arr)
            System.out.println(Arrays.toString(aa));

    }
}