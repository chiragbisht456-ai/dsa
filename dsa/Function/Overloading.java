package dsa.Function;

import java.util.Arrays;

public class Overloading {
    public static void main(String[] args) {
        fun(23);
        fun("chirag");
        demo(232,232,323,43,5,35);
    }
    static void fun(int a ){

    }
    static  void fun( String name ){
        System.out.println(name);
    }
    static  void demo(int ...v){
        System.out.println(Arrays.toString(v));
    }

}
// system overloading means a function can have same funxtion name but should have differnet argument
