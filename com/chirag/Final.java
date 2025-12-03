package com.chirag;
/*
basically packages helps you to put all the class
static variable are not dependent on object

 */
public class Final {
    public static void main(String[] args) {

        Human chirag = new Human(22, "chirag", 10000, false);
        Human rahul = new Human(22, "rahul", 10000, false);
     Final obj = new Final();
        System.out.println(Human.population);


      obj.gretting();

    }
static void funA(){
  // gretting();// this static function depends on the an object
    /*
    so you cannot access non static stuff without referencing their instance
    hence you have to reference it
     */
    Final obj = new Final();
    obj.gretting();
}

    // we know that something which is not static , belong to the object
   void  gretting() {
        System.out.println("hello object ");
    }
}