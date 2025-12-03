package dsa.STRINGBUILDER;

public class Comparison {
    public static void main(String[] args) { // commmand line argument
        String a = "chirag";
        String b = "chirag";
        System.out.println( a==b);
        String name1 = new String("CHIRAG");
        String name2 = new String("CHIRAG");
        System.out.println( name1 = name2);
        // this is a comparitor
        System.out.println(name1.equals(name2));
        // this is a method
        System.out.println(name1.charAt(1));

    }
}
/*
a and b both are pointing to the same object
cheack if the ref variable is pointing to the same object
 how to create different object ot same value
 string a  = new string ("chirag")
  string b  = new string ("chirag")\]
  then a== b  will be false\
  Operator / Method	What it compares	Works on	Example
==	Memory address (reference)	Primitives & object references	a == b
.equals()	Content / values	Objects (like String, wrapper classes, custom classes)
== in this both the ref variable are pointing to  the same memory pool
equals to just care about the value
class is the collection of named property and functions



 */