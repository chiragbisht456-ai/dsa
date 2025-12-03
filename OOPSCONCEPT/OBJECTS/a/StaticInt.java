package OOPSCONCEPT.OBJECTS.a;

public class StaticInt {
    // demo to show the intialisation of the static variable
    static int a = 4;
    static int b;
     //  will only runs once when the class is loaded
    static {
        System.out.println(" i am in static block ");
        b = a+ 5;
    }


    public static void main(String[] args) {
         StaticInt obj = new StaticInt();
        System.out.println( StaticInt.a + " "+  StaticInt.b);

    }


}
