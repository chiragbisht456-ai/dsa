package OOPSCONCEPT.OBJECTS.Polymorphism;/*
int [] no = new int [5];
String [] name =  new  String[5];
1.)---->data type  / reference variable  ----> object (heap memory)
the object is the thing in memory that holds the data
 box that holds the data inside it

 2.)--> you can create your own data type
 Student [] students = new student[5];
  Student chirag;
  so chirag will have all the property of which the
  student class have


3.) classes are the named group of property and methods

    so if there is a class of car which has
    the following properties and method--
    1) engine
    2)price
    3) seats

  --> so it acts as a template from which we can make cars
  __>  maruti ( high engine , 2 lakh , 4 seats)
  --->toyata (carbide engine  , 4 lakhs , 9 seats)

  --> can these classes can live physcially  --->
  no it cannot live physically
  ---> the only livable thing is car which lives physically
  --> so these things which live physcially is called as objects


4.)  object is a instance of the class
     instance is a physcial stuff of that class
     when baby is born it is instance of the class


 5.) so class is a logical construct and the  object
 is a phyical reality( which really ocupies some space)




6.) 💬 “A data type defines the type and size of data a variable holds.”
2. Two Main Categories of Data Types

Java has two big types:

Category	Examples	Stored In	Explanation
Primitive	int, float, double, char, boolean, byte, short, long	Stack memory	Stores actual values directly.
Non-primitive (Reference)	String, Array, Class, Object, Interface	Heap memory	Stores reference (address) to the object, not actual data.

in  java you can make your own data type
class Student {
    int rollNo;         // data (state)
    String name;

    void displayInfo() {   // behavior (method)
        System.out.println(rollNo + " " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create an object of our custom data type
        Student s1 = new Student();

        s1.rollNo = 101;
        s1.name = "Chirag";
        s1.displayInfo();  // Output: 101 Chirag
    }
}
You can make many objects from one class — each holding different data but sharing the same structure.


7.) object has mainly 3 properties -""
   ---> state of an object --- represent data or characterstics of the object
   --> like color , model , speed
   2) behaviour of the object -->
   represent the action or operation the object can perform
   3)idnetity -) to give different identity ot to the object
   4)behaviour refer to the action or operations . a car can have
   start()
, accelearate() ,or brake () method

8.) . operator is used to link the reference variable with the instance variable
student1.rollno  . you access any instance variable

varaible that is declared inside the class
9.)

 */
/*
         student s 1 = new student ();
         compile time            ..        runtime  --- > alll the check has happened then the memory is allocateed during the runing of the program
         all the execution and the  conversion takes place
Dynamic memory allocation means that memory for objects is allocated at runtime (while the program is running) — not at compile time.
1.) instantiated
student chirag = new chirag();
 chirag  is a  constructer which can be  used to assign the value to the properties which is inherit by the object from  the class

 so basiocally helps to remove the old method in which we have to assign the properties with the individual value by linking them with the  clas
 so class can have the templete of the default consstructer
 which then can be used by the object

thils keyword will change repalcing name  of the ref variable itsellf


2.) it allocate memory at the runtime
student one  = new student()'
student two = one ;

3.)  final varlaible values cannot be change again
and it should be inititialize
it can only make change in non primitive balue
but it can point to that original jobnject only  uou cannor reassign it

finialize is for  to destroy the object manually
it will be done by the jkava only
by using the garbage collecter

 */



