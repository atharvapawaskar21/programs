package Patterns;

import java.util.Scanner;

public class Pattern16 {
    public static void print16(int n){

        for(int i=0;i<n;i++){
            char ch = (char)('A'+ i);
            for(int j=0;j<=i;j++){
                System.out.print(ch+ " ");
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of pattern16 :");
        int n = sc.nextInt();
        print16(n);
    }
}
