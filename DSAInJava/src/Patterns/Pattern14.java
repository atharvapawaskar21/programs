package Patterns;

import java.util.Scanner;

public class Pattern14 {
    public static void print14(int n){

        for(int i=0;i<n;i++){
            for(char ch='A';ch<='A'+i;ch++){
                System.out.print(ch+ " ");
            }
            System.out.println();

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of pattern14 :");
        int n = sc.nextInt();
        print14(n);
    }
}
