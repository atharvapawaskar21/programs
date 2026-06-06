package Patterns;

import java.util.Scanner;

public class InvertedTriangle{
    public static void print3(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of Invereted Triangle: ");
        int n = sc.nextInt();
        print3(n);
    }
}