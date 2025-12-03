package OOPSCONCEPT.OBJECTS.Polymorphism;
/*
so bacially recursion means a function calling itself
 */
public class Revison {
    public static void main(String[] args) {

fibo(0);


    }
   static int fibo( int n ){


        if( n<2){
            return 1 ;
        }


        return fibo(n-1)+ fibo (n-2);


   }





}




/*




 */

/*
so here the thing is class has both static and non static member
so its is not something which is new  and in the above line name a
and roll_no both are non-static means it belongs to the object \
that we are going to make .which is going to be personal or specifc to
each object we are going to create

but the non-static member belongs to the class
what does this indicate it means that it is uniform to all the object
which you cannot change
so you can access it thorugh the class
it is something shared by all the object

so to put simply
1.) there  is a logical construct
2.) there is a physical construct
physical construct occupy the space in memory
so what if you want to run a program
but to run the the program only object have acess the space
main is the entry point of the program and its static method means only the class can
access it

 */