package src.ipea;

import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
//        Box box1 = new Box();
//
//        System.out.println(box1.l +""+ box1.w +""+ box1.h);
//        BoxWeight box3 = new BoxWeight();
//        BoxWeight box4 = new BoxWeight(3,4,5,6);
//        System.out.println( box3.h +""+box3.weight);


        Box box5 = new BoxWeight( 2,3,4,5);
        System.out.println(box5);


        // there are many variable in both parent and child classes
        // you are givven aaccess to variable that sre the ref type
        // parent have no idea of the weight ,, boxweight class do care what tha parent class contain
        // but the below class know about the above hence it is not allowed
//        BoxWeight box6 = new Box();



    }
}
/*
id parent is refer to the object of the child class it cannot do it

 */