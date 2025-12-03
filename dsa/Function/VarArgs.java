package dsa.Function;
// variable length argument
import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(2,3,43,434,53,43634,643);
        multiple(2,3,4,454,64,6,646);





    }
    static void fun(int...v ){
        System.out.println(Arrays.toString(v));
    }
    static void multiple(int a , int b, int...vv){

    }

}
