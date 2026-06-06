package javaCollectionInterface.java;

import java.sql.SQLOutput;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class learnSet {
//    public static void main(String[] args) {//implementation of hashset
//        Set<Integer> set = new HashSet<>(); //it is stored in random way
//        set.add(50);
//        set.add(30);
//        set.add(80);
//        set.add(40);
//        set.add(20);
//
//        System.out.println(set);
//    }

//    public static void main(String[] args) //implementation of LinkedHashSet
//        Set<Integer> set = new LinkedHashSet<>();//it prints in the same order as the order we are mentioning while adding
//
//        set.add(10);
//        set.add(20);
//        set.add(10);
//        set.add(40);
//        set.add(10);
//        set.add(30);
//
//        System.out.println(set.remove(10));
//
//        System.out.println(set);
//    }

    public static void main(String[] args) {// implementation of hashset
        Set<Integer> set = new TreeSet<>(); //it prints in the chronological order no matter how you have added or arranged it while giving input

        set.add(20);
        set.add(10);
        set.add(40);
        set.add(10);
        set.add(30);

        System.out.println(set);

        System.out.println(set.remove(10));

        System.out.println(set);
    }

}

