package oops3.learnPackage;

//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;

import oops3.learnEncapsulation.mainInEncapsulation;

import java.util.*;



public class mainClass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        Teacher obj = new Teacher();
        obj.teachingClass = 14;
//        obj.id=12345;
        System.out.println(obj.teachingClass);

//        mainInEncapsulation.printhello();
    }
}
