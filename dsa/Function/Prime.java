package dsa.Function;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(prime(n));
    }

    private static boolean prime(int n) {
        if (n <= 1) {
            return  false ;
        }
        int count =  1;
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                count += 1;
            }

        }
        if(count==2){
          return true ;
        }
        else{
            return false;
        }
    }
}
