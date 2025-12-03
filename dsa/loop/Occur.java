package dsa.loop;

import java.util.Scanner;

public class Occur {
    public static void main(String[] args) {
        Scanner in  =  new Scanner(System.in);
        int num = in.nextInt();
        int digit = in.nextInt();

        String str = Integer.toString(num);
        int len =  str.length();
        int count = 0;
        while(len >0){
            int p =  num%10;
            if( p== digit){
                count+=1;
            }
            num = num/10;
            len--;

        }
        System.out.println(count);




    }
}
