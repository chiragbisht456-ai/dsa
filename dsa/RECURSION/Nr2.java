package dsa.RECURSION;


/*
 if there is no condition given in the recursion
 then the stack will overlflow and give the stack overflow error

it also helps us to solving a bigger / complex problem in simpler way
you can convert the recursion solution into itereation and vise versa
and the space complexity is also important

use the recursion tree to vizualize the stuff





 */
public class Nr2 {
    public static void main(String[] args) {


        print(1);
    }
    static  void  print(int n ){

        if( n == 5){
            return ;
        }
        System.out.println(n);
        print( n+1 );
    }

}
