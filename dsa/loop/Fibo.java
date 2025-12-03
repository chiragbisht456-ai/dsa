package dsa.loop;

import java.util.Scanner;

public class Fibo{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int a = 0;
        int b = 1;
        int sum = 0;
        if ( n==0 ){
            System.out.println(a);
        }
        if(n==1){
            System.out.println(b);
        }
        for (int i = 2; i <= n; i++) {
            sum = a + b;
            a = b;
            b = sum;

        }
        System.out.println(sum);
    }
}
