package OOPSCONCEPT.OBJECTS.INTERFACE;

import java.sql.SQLOutput;

public class Eletricengine implements  Engine{
    @Override
    public void start() {
        System.out.println(" start the eleetric engine ");
    }

    @Override
    public void stop() {
        System.out.println( " stop the eletric engine");
    }

    @Override
    public void acc() {
        System.out.println("accelerate the engine ");

    }
}
