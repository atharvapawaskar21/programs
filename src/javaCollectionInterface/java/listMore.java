package javaCollectionInterface.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class listMore {
    public static void main(String[] args) {

        List<String> fruits = new ArrayList<>();

        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Kiwi");

        for (int i =0;i<fruits.size();i++){
            System.out.println("fruit is "+ fruits.get(i));
        }

        for (String fruit : fruits){
            System.out.println("for each fruit "+ fruit);
        }

        Iterator<String> fe =  fruits.iterator();
        while(fe.hasNext()){
            System.out.println("iterate "+ fe.next());
        }


        List<String> smallList = fruits.subList(1, 3);
        System.out.println(smallList);

    }
}
