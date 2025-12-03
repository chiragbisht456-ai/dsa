package dsa.Function;

public class Swap {
    public static void main(String[] args) {
     String  name = "chirag bisht";
        int a = 10;
           int b = 30;
        //swap the number
                   swap( 13,34);

    }
   static void swap(int a , int b) {
       int temp = a;
       a = b;
       b = temp;
       System.out.println(a +""+ b);
// this change will be valid in this function scope only
       // in the non primitive type the value will be change
   }
}
/*
for the primiteves int short int char pass the value
object and stuff me  passing value by the reference
 */