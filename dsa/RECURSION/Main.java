package dsa.RECURSION;
/*
Constructor

✔️ Initializes the object
✔️ Sets values to fields

Method

✔️ Performs actions
✔️ Contains logic, calculations, printing, etc.
 */


/*
recursion basically means a function is calling a function
 */
public class Main {


    public static void main(String[] args) {
        // write a function, that prints hello world
        message();
    }
    static void message (){
        System.out.println(" hello world");
        message2();
    }
    static void message2(){
        System.out.println( " hello world ");
    }




}
