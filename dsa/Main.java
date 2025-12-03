package dsa;
/*
searaching means searching for something lmao
1.) linear search
whether the element can can be assessed or not
start searching from the first element until you get that element dumb nigga
return -1 when value does not exist
and we are using the for loop is
time complexity >:
         BEST  case o(1) element you are  searching for is at the first index\
         means that the element found is at the first index
         in searching comparison is most used thing ]
       at the best case the number will be found at the oth index
       at max it is goona make only one comparison  so the size of the array
       worst case is you dont found the item
       iterate or go through every item in the end it say i dont find it\
       if the  size of arrayis 100 it will have to make 100 comparsion
       so it is taking second and increase with the time
       jese jese time bad raha haaa bese time and size is growing and that is
       called the time complexity
       in the best case item will be at the first index
       so it constant
        how the times grow as your time grows



     */
public class Main {
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 54, 454, 4545, 32432, 24342, 24, 24};
        int target = 19;
        boolean ans = linearSearch7(nums, target);
        System.out.println(ans);
    }

    static boolean linearSearch7(int[] arr, int target) {
        if (arr.length == 0) {
            return false;
        }
        for (int element : arr) {
            if (element == target) {
                return true;
            }
        }

//        for (int i =0 ; i<arr.length;  i++ )
//        {
//            int element = arr[i];
//            if(element == target){
//                return i;
//            }
//        }
        return false;

    }

}
