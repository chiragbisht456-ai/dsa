package dsa.RECURSION;
/*
write a function that takes in a number and prints it
print first 5 numbers : 1,2,3,4,5 .
this is a function calling another
the body and the defination of the function is same
the main function is what is called the first
while the function is not finished executing it will remain in stack
main function is called and then the print1 fucntion is called
print1 , print2 , print3 then ... print 5
when a function finishes the executing it is removed form the stack and the flow
of the program is restored .
5...4...3....2...1.....main
why are we making the function again and again if its is doing the same task
of the print


everything in the stack is going on

 */
public class Numberexample {

    public static void main(String[] args) {
        print1(1);
    }

    static void  print1(int n ){
        System.out.println(n);
        print2( 2 );
    }
    static void print2 ( int n){
        System.out.println(n);
        print3(3 );
    }
    static void print3(int n){
        System.out.println(n);

    }


}
