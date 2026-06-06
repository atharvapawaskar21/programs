package VariablesAndDatatypes;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Value:");
        double myNumber = sc.nextDouble();

        if(myNumber == (int)myNumber){
            System.out.println("It's an Integer.");
        }else{
            System.out.println("Its not an integer.");
        }
    }
}
