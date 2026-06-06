package oops3.learnEncapsulation;

import oops3.learnPackage.person;


public class mainInEncapsulation {


    public static void printhello(){
        System.out.println("Hello");
    }
    static{
        System.out.println("firstly this will be printed");
    }


    public static void main(String[] args){

       mainInEncapsulation.printhello();

        person p1 = new person();


//        System.out.println(p1.getAge());

        person p2 = new person();
        person p3 = new person();


        System.out.println(person.count);
        System.out.println(person.scientificName);
        System.out.println(Math.PI);
        


//
//        System.out.println("the max n0. is " + Math.max(3,6));


    }
    static{
        System.out.println("second");
    }


}
