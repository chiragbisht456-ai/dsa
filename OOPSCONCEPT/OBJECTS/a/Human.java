package OOPSCONCEPT.OBJECTS.a;

public class Human {
    int age;
    String name;
    int salary;
    boolean married;
    static  long population ;


    static  void  message() {
        System.out.println(" hello world ");
        //System.out.println(this.age); you cannot access this bvecasue it belong to the object
    }



    public Human(int age, String name, int salary, boolean married) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.married = married;
        Human.population +=1 ;
    }

}
