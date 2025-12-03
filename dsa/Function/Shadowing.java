package dsa.Function;

public class Shadowing {
    static  int x ;
    // this will be shadowed
    public static void main(String[] args) {

        System.out.println(x);
         int x = 48; // the class variable will be shadowed
        // by this scope will begin when the value is intialize
// this is goona print x
        System.out.println(x);
        fun();
    }
    static void fun(){
        System.out.println(x);
    }

}
