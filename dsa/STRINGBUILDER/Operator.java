package dsa.STRINGBUILDER;

import java.util.ArrayList;

public class Operator {
    public static void main(String[] args) {
        System.out.println( 'a'+ 'b'); // it will add both the assci value
        System.out.println( "a "+ "b"); // it will concetatinate the string
        System.out.println( (char)('a'+3));
        System.out.println("a"+1);//a1
        System.out.println( "chirag " + new ArrayList<>());
        System.out.println( new Integer(65) + "" +new ArrayList<>() );

    }
}
/*
class Student {
    int rollNo;
    String name;
}

Student s1 = new Student();
s1.rollNo = 101;
s1.name = "Chirag";

Stack memory:                 Heap memory:
-------------------           --------------------------------
s1 ──────────────►            [ Student object ]
                            ┌──────────────────────┐
                            │ rollNo = 101         │
                            │ name = "Chirag"      │
                            └──────────────────────┘

 */

