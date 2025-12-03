package OOPSCONCEPT.OBJECTS.access;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        A obj = new A(34,"chirag") ;
        // need to do the few things
        // access the data members
        // modify the data members




        // internally there are some properties that cannot be access directlyl cause they are private
       obj.getNum();
           int n = obj.num;
        System.out.println(n );

    }
}
