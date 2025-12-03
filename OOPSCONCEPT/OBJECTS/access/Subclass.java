//package OOPSCONCEPT.OBJECTS.access;
//
//import com.sun.jdi.PathSearchingVirtualMachine;
//
//public class Subclass  extends  A{
//
//
//    public SubClass(int num, String name) {
//        super(num, name);
//    }
//
//    public static void main(String[] args) {
//        SubClass obj = new SubClass ( 45 , " chirag");
//        int n = obj.num ;
//        // so the protected member can be accessed by the subclass
//        // subclass reference variable
//        // the original class has no idea bout the subclass
//        class Sububclass extends  SubClass{
//            public Sububclass(int num ,String name  ){
//                super(num , name);
//
//
//
//            }
////
//            public static void main(String[] args) {
//                Sububclass obj = new Sububclass(34,"chirag");
//                int n = obj.num ;
////                 it can also be accessed by the subclass of the subclass
//
//            }
//        }
//
//    }
//
//}
