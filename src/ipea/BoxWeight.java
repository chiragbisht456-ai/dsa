package src.ipea;

public class BoxWeight  extends  Box{
    double weight;
    public BoxWeight(){
        this.weight = -1;
    }
    public BoxWeight(double l ,double h, double w ,double weight) {
        super(l, h, w);//this call the parent class constructer
        //this is use to intialize values present  in the parent class
        this.weight = weight;
    }
    BoxWeight(BoxWeight other){
        super(other);
        weight = other.weight;

    }
}
/*

+Box(Box old) → copies base dimensions.

BoxWeight(BoxWeight other) →
calls that parent copy constructor, then copies weight too.
class BoxWeight extends Box {
    double weight;

    // Copy constructor
    BoxWeight(BoxWeight other) {
        super(other);          // calls Box(Box old), copies h, l, w
        this.weight = other.weight;  // copies weight
    }
}

 */