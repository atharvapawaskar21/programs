package Generics_And_Wrapper;

import java.util.ArrayList;

public class learnGenerics {
    public static void main(String[] args) {

        Dog<String,String> d1 = new Dog<>("abc123","Tom");
        Dog<String,String> d2 = new Dog<>("efg456","Leo");

        Dog<Integer,String> d3 = new Dog<>(12,"Sheru");
        System.out.println(d1.id+d1.name);
        System.out.println(d2.id+d2.name);
        System.out.println(d3.id+d3.name);

        System.out.println(d3.getId());

       // ArrayList<Integer> a= new ArrayList<>();

    }
}
class Dog<E,V>{
    E id;
    V name;

    public Dog(E id,V name ){
        this.id = id;
        this.name = name;
    }
    E getId(){
        return id;
    }
}