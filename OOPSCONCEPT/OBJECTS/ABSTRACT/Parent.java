package OOPSCONCEPT.OBJECTS.ABSTRACT;

public abstract  class Parent {
    int age ;

    public Parent(int age) {
        this.age = age;
    }
    static void  hello()
    {
        System.out.println(" hey");
    }
    void normal(){
        System.out.println( " here is a normal");

    }// this can be override by the child class
    abstract  void career ( );
abstract  void partner(  );


}
