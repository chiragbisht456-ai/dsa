package OOPSCONCEPT.OBJECTS.access;

public class ObjectDemo {

    int num ;
 float gpa;

    public ObjectDemo(int num , float gpa) {
        this.num = num;
        this.gpa = gpa ;
    }



    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }


    public static void main(String[] args) {
        ObjectDemo obj1 = new ObjectDemo(34,56.7f) ;
        ObjectDemo obj2= new ObjectDemo( 67 ,54.6f);


        if ( obj1 == obj2){
            System.out.println( " is equal");
        }
        if( obj1.equals(obj2)){
            System.out.println(" equals to ");
        }
//        System.out.println(objj.hashCode());
    }
//hashcode is a random number which is given by the algorithm
    // takes the object and put a mathematical algorithm over it

}
