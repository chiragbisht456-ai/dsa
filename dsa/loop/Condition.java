package dsa.loop;

import java.util.Scanner;

public class Condition {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
//        int n =in.nextInt();

//        for (int i = 1; i <= n;i++){
//            System.out.println(i);
        // while loops
//        while ( n<=5){
//            System.out.println(n);
//             how many times the loop will run
//            n+=1;
//                         int a  = in.nextInt();
//                         int b  = in.nextInt();
//                         int  c  = in.nextInt();
//                          int max =a;
//                         if ( max < b){
//                             max= b;
//                         }
//                         if (max <c){
//                             max =c;
//
           String word = "jello";
//            char ch = word.charAt(0);
             char ch = in.next().trim().charAt(0);

             if (ch >= 'a' &&  ch <= 'z'){
                 System.out.println("lowercase");

             } else{
                 System.out.println("uppercase" );

             }

        System.out.println(ch);




        }
    }

