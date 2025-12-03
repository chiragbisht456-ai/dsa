package com.chirag;
//  👉 Ek variable bana rahe hain jisme ek object ka reference store hoga
// obj1 aur obj2 dono same memory wale object ko point karenge.
public class Singleton
{
    private Singleton(){

    }
    private static Singleton instance ;


    public static Singleton getInstance(){
        //check whether  the object is created or not
        if(instance == null){
            instance = new Singleton();

        }
        return instance;
    }
}
