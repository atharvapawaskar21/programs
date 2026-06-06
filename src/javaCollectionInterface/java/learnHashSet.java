package javaCollectionInterface.java;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;


class Student {

    int rollno;
    String name;

    public Student(int rollno,String name) {
        this.rollno = rollno;
        this.name = name;


    }

    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return rollno == student.rollno;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rollno);
    }
}

public class learnHashSet {
    public static void main(String[] args) {

        Set<Student> set = new HashSet<>();

        Student s1 = new Student(1,"Niggu");
        Student s2 = new Student(1,"Gotya");

        System.out.println(s1.equals(s2));

        set.add(new Student(1,"Atharva"));
        set.add(new Student(1,"Atharva"));
        set.add(new Student(1,"Atharva"));

        System.out.println(set);

//        Set<Integer> set = new HashSet<>(); //it is stored in random way
//        set.add(50);
//        set.add(30);
//        set.add(80);
//        set.add(40);
//        set.add(20);
//
//        System.out.println(set);
    }
    }
