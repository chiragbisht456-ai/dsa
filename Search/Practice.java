package Search;

public class Practice {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6, 7};


    }

    public static int splitarray(int[] arr, int k) {
        int start = 0;
        int end = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            start = Math.max(start, arr[i]);
            end += arr[i];

        }
        int sum = 0;
        int pieces = 1;


        while (start <= end) {
            int mid = start + end / 2;
            for (int nums = 0; nums < arr.length - 1; nums++) {
                if (sum + arr[nums] > mid) {

                    pieces++;
                } else {
                    sum += arr[nums];
                }


            }
            if (pieces > k) {
                start = mid + 1;


            } else {
                end = mid;

            }


        }
return end ;
    }
}
