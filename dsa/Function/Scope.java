package dsa.Function;

public class Scope {
    public static void main(String[] args) {
        int a = 10; // this is already intiialize the bloock
        int b =40;
        {
            a = 45;
            //value intialize in this block wlll remain this block
int c = 98;

            // values intizialise in this block then it will used only in this block
       // same goes with the string// so
            // anyhting initizialing in this block can be used only htis block but if initizilize outside the block can be used it inside the block or can be updated
        }

















        System.out.println(a);
    }


    static void random(int marks){
        int num = 45;
        System.out.println(num);
        System.out.println(num);
        System.out.println(marks);
    }

}
