package com.chirag;
/*
outside class cannot be static
inner class should be static why because the innerr
class is not dependent on the obj of the outside class
 */

public class Innerclass {
    static  class Test{
           String name ;
           public Test(String name){
               this.name = name;
           }
//           @Override
//           public String toString(){
//               return name;
//
//           }

     }

    public static void main(String[] args) {
        Test a  = new Test("dhanji");
        Test b  = new Test("hello");
//        System.out.println(a.name);
//        System.out.println(b.name);
    }
}
