package OOPSCONCEPT.OBJECTS;

public class Student {


    public static void main(String[] args) {




  Stu s1 = new Stu(23,"chirag",34);
        Stu  random = new Stu(s1) ;

//so the new keyword is dynamically creating a memory space in the heap memory
// and its address is pointing to the ref variable in the stack memory
// when your program is running the memory is allocated
        // compile time is for the checks
        System.out.println(s1.marks);




    }


    }

class Stu
{
    int rno ;
    String name ;
    float marks ;

    Stu(){
        this.marks =12 ;
        this.name = " chirag";
        this.rno=23;;
    }
    // so it will cheack if the  filled one exist
    Stu(int r , String name , float m ){
          this.name = name;
          this.marks = m;
          this.rno = r ;

    }

    // this is basiocally a copy consturcter

    Stu( Stu other ){
 this.name = other.name ;
    }



        // THIS IS HOW YOU CALL A CONSTRUCTER FORM CANOTHER CONSTRUCTOR
        //nside the constructor:
        //
        //this → refers to the new object (s2) being created.
        //
        //other → refers to the existing object (s1).
        //
        //The code copies data:
        //
        //this.name = other.name; → copies "Chirag"
        //
        //this.rno = other.rno; → copies 23
        //
        //this.marks = other.marks; → copies 12.0f


}
