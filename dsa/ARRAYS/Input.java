package dsa.ARRAYS;

import java.util.Arrays;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//
//        int arr[] =  new int[5];
//        System.out.println(Arrays.toString(arr));
//        for (int i = 0; i < arr.length ; i++) {
//            arr[i ] = in.nextInt();
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//
//
//            for (int num : arr){
//                System.out.println(num);
//                // for every element in THE array print the element
//                          }
//        }
        // array of object
        String[] str = new String[4];
        for (int i = 0; i <str.length ; i++) {
            str[i]= in.next();

        }
        System.out.println(Arrays.toString(str));
        // modify
        //str[1] = "chirag";
        for (String element : str){
            System.out.println(element);
        }
    }
}
