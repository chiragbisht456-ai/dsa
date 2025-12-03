package OOPSCONCEPT.OBJECTS.ABSTRACT;

public class Main {
    public static void main(String[] args) {
        Son son = new Son(34);
        son.career();
        // this is gonna run the sun career




        Daughter daughter = new Daughter(34);
        daughter.career();
        Parent.hello();

        // you cannot create object  of an abstract class
        //so you also cannot create abstract constructer

    }
}
