package Search;

/*
floor is refer to the smaller or ewual to the target and highest
in term of all the number behind the target element

start target end
end target start
if answer not found it is not in the range
then```=

so the answer is end
start +1 = end
end= start-1
 */
public class Floor {
    public static void main(String[] args) {

        int arr[] = {2, 3, 4, 5, 6, 8, 9, 10, 13};
        int target = 87;
        int ans = abc(arr, target);
        System.out.println(ans);
    }

    static int abc(int[] arr, int target) {

        //what if the target element is greater than the greatest element in the array


        int start = 0;
        int end = arr.length - 1;

        boolean isasc = arr[start] < arr[end];


        while (start <= end) {
            // mid =(s+e)/2 might be s + e exccedd the range of the integer
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isasc) {
                if (target < arr[mid]) {
                    end = mid - 1;

                } else if (target > arr[mid]) {
                    start = mid + 1;


                }
            } else {

                if (target > arr[mid]) {
                    end = mid - 1;

                } else if (target < arr[mid]) {
                    start = mid + 1;


                }
            }
        }

        return arr[end];

    }
}
