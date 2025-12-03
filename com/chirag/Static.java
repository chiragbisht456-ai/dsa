package com.chirag;

import java.lang.reflect.Array;

//demo to show intitialisation of static variable
// resplve during the cthe compile time
/*
system is a inbuilt class present in java lang package
out is a static variable inside system class of type of type printstream
println is a method present in the printstream class
 */
public class Static {
    static int a = 4;
    static int b;


    static{
        System.out.println("i am in a static block");
        b= a*5;
    }

    public static void main(String[] args) {

        System.out.println(Static.a +"  "+ Static.b);
        Static.b+=3;
        System.out.println(Static.b);
        // will only runs one when the first obj is created when the class is loaded for the first time
    }
}
