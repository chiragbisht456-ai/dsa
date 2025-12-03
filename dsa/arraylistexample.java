package dsa;

import java.util.ArrayList;
import java.util.Scanner;

public class arraylistexample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
//        list.add(34);
//        list.add(45);
//        System.out.println(list);
//
//list.set(0,99);
//list.contains(3);
        Scanner in = new Scanner(System.in);
        for (int i = 0; i <5 ; i++) {
            list.add(in.nextInt());

        }
for(int a : list ){
    System.out.println(a);
}
        for (int i = 0; i < 5; i++) {
            System.out.println(list.get(i));
        }

        System.out.println(list);

        /*
        now see how to array list work properly
so no size is required in this
but the size if fixed
when the arraylist is filled with the certain amount
it will double the size of the array
it will take the old capacity and put it into the new capacity
it will take the previous grouth and











         */
    }
}
