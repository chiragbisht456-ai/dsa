package dsa.Function;

public class Str {
    public static void main(String[] args) {
//        String messege = greet();
//        System.out.println(messege);

        String  per = mygreet( "hello");

    }

    private static String mygreet(String  name) {
        String messege = "  hello + " + name ;
        return  messege;
    }

    static String greet(){
        String greet = "how are  you";
        return greet ;
    }


}
