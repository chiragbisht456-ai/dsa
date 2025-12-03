
package Search;

public class Smallestletter {
    public static void main(String[] args) {

        char[] letters = {'c', 'f', 'j'};
        char target = 'd';

        char ans = nextGreatestLetter(letters, target);
        System.out.println(ans);
    }

    public static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;
        

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        // Wrap-around if no greater letter is found
        return letters[start % letters.length];
    }
}
