package dsa.RECURSION;
/*
f(n) = 0(1)+ f(n/2)<--- this is a recurrence relation
types of recurranc relation -->
linear recurence relation _-----> fibo
divide and conquer ----> binary search (here search space is reduced by n/2 )
 */


/*
important things
arguments ----> will give the next function call
return type
body of a fucntion----> specific type

these s and e are chaging   and pass in the function call in the fuction call
this mid value is  specific requied in the body

 */


public class Binarysearch {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6};
        int target = 10 ;

        System.out.println(binsearch(arr, arr.length, 0, 34));


    }
    static int binsearch( int [] arr , int e, int s  ,int target ) {

    int m = e+s /2;

  if ( e>s) {
     return -1 ;
  }
    if ( m == target){
        return m ;
    }
    if(  target < m) {
        return binsearch(arr, m -1 , 0, target);}

return binsearch(arr, arr.length, m+1, target);
    }


}
