package VariablesAndDatatypes;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        float km;
        double miles;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter distance in kilometers:");
        km = sc.nextFloat();
        miles = km/1.609;
        System.out.println("Distance in miles:"+miles);


    }
}
