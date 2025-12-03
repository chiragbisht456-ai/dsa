package OOPSCONCEPT.OBJECTS.ABSTRACT;

public class Daughter extends  Parent {
    public Daughter(int age) {
        super(age);
    }

    @Override
    void career() {
        System.out.println( " i am going to be a coder");
    }

    @Override
    void partner() {
        System.out.println(" i love ironman");
    }
}
