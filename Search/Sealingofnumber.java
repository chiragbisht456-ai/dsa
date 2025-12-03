package Search;
  // celing of the number
/*
smallest element in array greator or target
14 ---> 16
start <= end
 start taarget end
 end target  start

 */
public class Sealingofnumber {
      public static void main(String[] args) {

          int arr[] = {2,3,4,5,6,8,9,10,13};
          int target = 7;
          int ans = abc(arr, target);
          System.out.println(ans);
      }

      static int abc(int[] letters, int target) {
          if (target > letters[letters.length -1 ]){
              return -1;
          }

          // to find whether the array is sorted or not

          int start = 0;
          int end = letters.length - 1;

          boolean isasc = letters[start] < letters[end];


          while (start <= end) {
              // mid =(s+e)/2 might be s + e exccedd the range of the integer
              int mid = start + (end - start) / 2;

              if (letters[mid] == target) {
                  return mid;
              }

              if (isasc) {
                  if (target < letters[mid]) {
                      end = mid - 1;

                  } else if (target > letters[mid]) {
                      start = mid + 1;


                  }
              } else {

                  if (target > letters[mid]) {
                      end = mid - 1;

                  } else if (target < letters[mid]) {
                      start = mid + 1;


                  }
              }
          }

          return letters[ start] ;

      }
  }