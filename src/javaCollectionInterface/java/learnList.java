package javaCollectionInterface.java;

import java.util.List;
import java.util.ArrayList;

public class learnList {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(1);


        System.out.println(list.get(1));
        list.set(2,25);
        list.add(2,1000);
        list.remove(2);
        System.out.println(list.indexOf(20));
//        System.out.println(list.lastIndexOf(25));


        System.out.println(list);

//        list2.add(1);
//        list2.add(2);
//        list2.add(3);


//
//        System.out.println(list);
//        System.out.println(list.size());
//        System.out.println(list.contains(100));
//       System.out.println(list.isEmpty());
//        list.remove(Integer.valueOf(1));
//        list.retainAll(list2);

        //list.addAll(list2);
       // list.removeAll(list2);
//        System.out.println(list);

    }
}
