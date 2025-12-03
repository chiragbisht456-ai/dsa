package OOPSCONCEPT.OBJECTS.INHERITANCE;

public class BOXpRICE extends  Boxweight{
     double cost ;
      BOXpRICE(){
          super();
          this.cost = -1;



      }

      BOXpRICE( BOXpRICE other ){

          this.cost = other.cost;

      }

    public BOXpRICE(double l, double h, double w, double weight, double cost) {
        super(l, h, w, weight);
        this.cost = cost;
    }

    public BOXpRICE(double cost) {
        this.cost = cost;
    }


}
