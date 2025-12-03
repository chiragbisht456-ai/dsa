package dsa.Function;

import java.util.Arrays;

public class ChangeV {
    public static void main(String[] args) {
        int[]  arr ={ 1,223,434,53,5};
        change(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void change(int[] nums)
    {
        nums[0] = 99;

    }
    //we cannot change the arrays
    /*
    if you makes a change  to an object by the variable this ref
    variable will aslo be change
    and this a concept tof scoping
    the values that has been passed change in the refrence variable

     */
}
