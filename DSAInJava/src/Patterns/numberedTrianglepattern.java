package Patterns;

import java.util.Scanner;

public class numberedTrianglepattern{
    public static void print1(int n ){
        for(int i=1; i<n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println(" ");
        }
    }

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter order of numberedTrianglepattern :");
            int n = sc.nextInt();
            print1(n);
    }
}