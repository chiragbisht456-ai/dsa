package dsa.Function;

import java.util.Scanner;

//basically the function are used for the efficienty
public class Main {
    public static void main(String[] args) {
    int a =  sum2();
        System.out.println(a);
int sum = sum3(20 ,20);
        System.out.println(sum );
    }
    static int sum2()
    {
        Scanner in = new Scanner(System.in);
        int num1 = in.nextInt();
        int num2 = in.nextInt();
        int sum = num1 +num2;
        return sum;
        //iske bad kutch nhi ho sakta
    }
     static void sum()
     {
         Scanner in = new Scanner(System.in);
         int num1 = in.nextInt();
         int num2 = in.nextInt();
         int sum = num1 +num2;
         System.out.println(sum);
     }
     // we can also add the parameter
    static int sum3( int a , int b){
        int sum = a+b;
        return sum ;
    }


}
