package OOPSCONCEPT.OBJECTS.INTERFACE;
/*
so here you can avail multiple inheritance in which a different interface can have
multiple method  with the same name when called by the class does not create any problem
 */
public class Car implements  Engine , Brake , Media {
    @Override
    public void brake() {
        System.out.println(" i brake like a normal car");
    }

    @Override
    public void start() {
        System.out.println( " i start like a normal class");
    }

    @Override
    public void stop() {
        System.out.println( " i stop like a normal car");

    }

    @Override
    public void acc() {
        System.out.println(" i accelerate like a normal car ");
    }
}
