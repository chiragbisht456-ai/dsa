package OOPSCONCEPT.OBJECTS.a;

public class Main {
    public static void main(String[] args) {
        Human chirag  = new Human(22, "chirag bisht ", 1000 , false);
        Human jushal = new Human( 23," jushal kushawaha" ,60000, true );

        System.out.println( chirag.population);
                    fun();
                    // fun is avail by the class or static method



    }
    static void  fun(){
       // greeting ();
        // this greeting method cannot be use inside static method cause
        // it itself is  a non static method or belongs to the instance
        Main obj = new Main();
        obj.greeting();


    }



    void greeting(){
        System.out.println( "my name is chirag");
    }




}


