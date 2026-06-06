package Patterns;

import java.util.Scanner;

import static Patterns.EquilateralTriangle.print5;
import static Patterns.InvertedEquilateralTriangle.print6;

public class DiamondPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of Diamond Pattern: ");
        int n = sc.nextInt();
        print5(n);
        print6(n);
    }
}
