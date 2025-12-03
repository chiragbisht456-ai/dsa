package dsa.ARRAYS;

import java.util.Arrays;

public class maxitem {
    public static void main(String[] args) {
        int[] arr = {1, 23, 434, 343, 43};
        System.out.println(maxi(arr));
        System.out.println(max44(arr, 0, 3));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    static int maxi(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    static int max44(int[] arr, int start, int end) {
        if (end > start) {
            return -1;
        }
        if (arr.length == 0) {
            return -1;
        }

        int max = arr[0];
        for (int i = start; i < end; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }

        }
        return max;

    }

    static  void swap(int arr[] , int index1, int index2){
        int temp = arr[index1];
        arr[index1]= arr[index2];
        arr[index2]=  temp;
    }


    static void reverse(int[] arr) {
    int     start = 0;
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }


    }

}
