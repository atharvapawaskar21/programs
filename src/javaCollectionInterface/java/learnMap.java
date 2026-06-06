package javaCollectionInterface.java;

import java.util.*;

public class learnMap {
    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();

        map.put("IN","India");
        map.put("EN","England");
        map.put("AUS","Australia");

        Set<Map.Entry<String,String>> entries = map.entrySet();

        for(Map.Entry<String,String> entry : entries){
            System.out.println(entry.getKey()+", "+ entry.getValue());
        }

        ArrayList<String> keys = new ArrayList<>(map.keySet());
        Collection<String> values = map.values();

        System.out.println(keys);
        System.out.println(values);


    }
}
