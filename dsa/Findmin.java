package dsa;
// to find the minimum element in the array
public class Findmin {
    public static void main(String[] args) {
        int[] arr = {4, 5634, 6363, 6326, 3, 3, 3, 3662, 265};

        System.out.println(min(arr));

    }

    static int min(int[] arr) {
        int ans = arr[0];
        for(int i =0 ; i < arr.length; i++){
            if (arr[i]<=ans){
                ans = arr[i];
            }
        }
        return ans;
    }

}


