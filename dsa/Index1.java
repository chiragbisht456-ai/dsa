package dsa;

public class Index1 {
    public static void main(String[] args) {
        int[] arr ={4,5634,6363,6326,3,3,3,3662,265};
       int target =19;
        System.out.println(linearsearch(arr,target,0,4) );

    }

    static int linearsearch(int arr[], int target, int start,int end) {
        if (arr.length ==0){
            return -1;
        }
        for (int index = start ; index<=end ; index++){
            int element = arr[index];
            if (element == arr[index]){
                return index;
            }

        }
        return -1;
    }

}
