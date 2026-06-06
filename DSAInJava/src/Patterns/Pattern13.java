package Patterns;

import java.util.Scanner;

public class Pattern13 {
    public static void print13(int n){
        int num =1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num + " ");
                num +=1;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter order of pattern13 :");
        int n = sc.nextInt();
        print13(n);
    }
}
