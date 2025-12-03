package dsa.Function;

import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println( arm(n));

    }
    static  boolean arm(int n ){
        int ortignal  = n;

        int sum = 0;
           while(n>0){
               int rem = n%10;
               n=n/10;
               sum+= rem*rem*rem;
           }
           if (sum == ortignal){
               return  true;

           }
           return false;

    }


}
