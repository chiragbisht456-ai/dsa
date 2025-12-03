package OOPSCONCEPT.OBJECTS.Polymorphism;

public class Objectprint {
    int num ;

    @Override
    public String toString() {
        return "Objectprint{" +
                "num=" + num +
                '}';
    } // so this will be print first during the runtime


    public Objectprint(int num){
        this.num = num ;
    }




    public static void main(String[] args) {
        Objectprint obj = new Objectprint(54);
        System.out.println( obj);
    }

}
