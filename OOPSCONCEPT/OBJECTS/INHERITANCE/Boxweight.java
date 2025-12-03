package OOPSCONCEPT.OBJECTS.INHERITANCE;

public class Boxweight extends Box{
    double weight ;
    Boxweight(){
        this.weight = -1;

    }


    public Boxweight(double l, double h, double w, double weight) {
        super(l, h, w); // what is this ?
        // call the parent class constructer

        this.weight = weight;
    }
}
