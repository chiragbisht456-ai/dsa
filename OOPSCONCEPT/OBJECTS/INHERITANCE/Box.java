package OOPSCONCEPT.OBJECTS.INHERITANCE;


public class Box {
    double l;
    double h;
    double w;


    Box() {
        this.h = -1;
        this.l = -1;
        this.w = -1;
    }

    //cube
    Box(double side) {
        this.h = side;
        this.l = side;
        this.w = -side;
    }

    Box(Box old) {
        this.h = old.h;
        this.l = old.l;
        this.w = old.w;
    }

    Box(double l, double h, double w) {
        this.h = h;
        this.l = l;
        this.w = w;
    }

    public void info() {
        System.out.println(" running the box");
    }
}
