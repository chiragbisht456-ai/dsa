package dsa;

public class Digits {
    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};
        System.out.println(find(nums));  // should print 2 (12 and 7896 have even digits)
    }

    // count numbers with even number of digits
    static int find(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (even(num)) {
                count++;
            }
        }
        return count;
    }

    // check if a number has even digits
    static boolean even(int num) {
        int numOfDigits = digit(num);
        return numOfDigits % 2 == 0;  // shortcut (no need for if-else)
    }

    // count digits in a number
    static int digit(int num) {


        if (num == 0) return 1; // special case: 0 has 1 digit
       if (num <0)
       {
           num =num*1;
       }

        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;  // reduce number
        }
        return count;
    }
}
