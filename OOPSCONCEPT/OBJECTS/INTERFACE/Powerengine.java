package OOPSCONCEPT.OBJECTS.INTERFACE;

import java.sql.SQLOutput;

public class Powerengine implements Engine{
    @Override
    public void start() {
        System.out.println(" power engine start");
    }

    @Override
    public void stop() {
        System.out.println(" power engine stop");
    }

    @Override
    public void acc() {
        System.out.println( " power engine accelerated");
    }
}
